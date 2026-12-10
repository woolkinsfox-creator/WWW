package com.foxwoolkins.followeraddon.entity;
import com.foxwoolkins.followeraddon.client.gui.HireScreen;
import com.foxwoolkins.followeraddon.entity.ai.FollowOwnerGoalCustom;
import com.foxwoolkins.followeraddon.entity.ai.GunAttackGoal;
import com.foxwoolkins.followeraddon.inventory.FollowerInventoryContainer;
import com.mrcrayfish.guns.common.Gun;
import com.mrcrayfish.guns.entity.ProjectileEntity;
import com.mrcrayfish.guns.item.GunItem;
import forge.net.mca.entity.VillagerEntityMCA;
import forge.net.mca.entity.ai.relationship.Gender;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.MobEntity;
import net.minecraft.entity.ai.attributes.AttributeModifierMap;
import net.minecraft.entity.ai.attributes.Attributes;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.monster.MonsterEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.container.Container;
import net.minecraft.inventory.container.INamedContainerProvider;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.nbt.ListNBT;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.ActionResultType;
import net.minecraft.util.Hand;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraft.world.World;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.network.NetworkHooks;
import javax.annotation.Nullable;
import java.util.Optional;
import java.util.UUID;
public class FollowerEntity extends VillagerEntityMCA implements INamedContainerProvider {
    private static final DataParameter<Optional> OWNER_UUID = EntityDataManager.defineId(FollowerEntity.class, DataSerializers.OPTIONAL_UUID);
    private static final DataParameter HIRED = EntityDataManager.defineId(FollowerEntity.class, DataSerializers.BOOLEAN);
    private final Inventory followerInventory = new Inventory(36);
    public FollowerEntity(EntityType<? extends VillagerEntityMCA> type, World world) {
        super(type, world, Gender.NEUTRAL);
        this.setCanPickUpLoot(true);
    }
    public static AttributeModifierMap.MutableAttribute createFollowerAttributes() {
        return MobEntity.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 40.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.35D)
                .add(Attributes.ATTACK_DAMAGE, 4.0D)
                .add(Attributes.FOLLOW_RANGE, 32.0D);
    }
    @Override protected void defineSynchedData() { super.defineSynchedData(); this.entityData.define(OWNER_UUID, Optional.empty()); this.entityData.define(HIRED, false); }
    @Override protected void registerGoals() {
        this.goalSelector.addGoal(0, new SwimGoal(this));
        this.goalSelector.addGoal(1, new GunAttackGoal(this));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.2D, true));
        this.goalSelector.addGoal(3, new FollowOwnerGoalCustom(this, 1.15D, 8.0F, 2.5F));
        this.goalSelector.addGoal(4, new LookAtGoal(this, PlayerEntity.class, 8.0F));
        this.goalSelector.addGoal(5, new LookRandomlyGoal(this));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, MonsterEntity.class, true));
    }
    @Override public void aiStep() {
        super.aiStep();
        if (!this.level.isClientSide) {
            ItemStack slot0 = this.followerInventory.getItem(0);
            if (!ItemStack.matches(this.getMainHandItem(), slot0)) { this.setItemInHand(Hand.MAIN_HAND, slot0.copy()); }
        }
    }
    @Override public ActionResultType mobInteract(PlayerEntity player, Hand hand) {
        if (!isHired()) {
            if (this.level.isClientSide) { openHireScreen(); }
            return ActionResultType.sidedSuccess(this.level.isClientSide);
        } else if (isOwnedBy(player)) {
            if (!this.level.isClientSide && player instanceof ServerPlayerEntity) {
                NetworkHooks.openGui((ServerPlayerEntity) player, this, buf -> buf.writeInt(this.getId()));
            }
            return ActionResultType.sidedSuccess(this.level.isClientSide);
        }
        return super.mobInteract(player, hand);
    }
    @OnlyIn(Dist.CLIENT) private void openHireScreen() { Minecraft.getInstance().setScreen(new HireScreen(this.getId())); }
    public void shootGunAt(LivingEntity target) {
        ItemStack held = this.getMainHandItem();
        if (held.getItem() instanceof GunItem) {
            GunItem gunItem = (GunItem) held.getItem();
            Gun gun = gunItem.getModifiedGun(held);
            ProjectileEntity projectile = new ProjectileEntity(com.mrcrayfish.guns.init.ModEntities.PROJECTILE.get(), this.level, this, held, gunItem, gun);
            this.level.addFreshEntity(projectile);
            this.playSound(SoundEvents.GENERIC_EXPLODE, 0.8F, 1.4F);
        }
    }
    public boolean isHired() { return this.entityData.get(HIRED); }
    public void setHired(boolean hired, UUID owner) { this.entityData.set(HIRED, hired); this.entityData.set(OWNER_UUID, Optional.ofNullable(owner)); }
    @Nullable public PlayerEntity getOwnerPlayer() { return this.entityData.get(OWNER_UUID).map(uuid -> this.level.getPlayerByUUID(uuid)).orElse(null); }
    public boolean isOwnedBy(PlayerEntity player) { return this.entityData.get(OWNER_UUID).map(uuid -> uuid.equals(player.getUUID())).orElse(false); }
    public Inventory getFollowerInventory() { return this.followerInventory; }
    @Override public ITextComponent getDisplayName() { return new TranslationTextComponent("container.followeraddon.follower_inv"); }
    @Nullable @Override public Container createMenu(int id, PlayerInventory playerInv, PlayerEntity player) { return new FollowerInventoryContainer(id, playerInv, this); }
    @Override public void addAdditionalSaveData(CompoundNBT nbt) {
        super.addAdditionalSaveData(nbt);
        nbt.putBoolean("Hired", isHired());
        this.entityData.get(OWNER_UUID).ifPresent(uuid -> nbt.putUUID("Owner", uuid));
        ListNBT list = new ListNBT();
        for (int i = 0; i < this.followerInventory.getContainerSize(); ++i) {
            ItemStack stack = this.followerInventory.getItem(i);
            if (!stack.isEmpty()) {
                CompoundNBT itemNbt = new CompoundNBT();
                itemNbt.putByte("Slot", (byte) i);
                stack.save(itemNbt);
                list.add(itemNbt);
            }
        }
        nbt.put("FollowerItems", list);
    }
    @Override public void readAdditionalSaveData(CompoundNBT nbt) {
        super.readAdditionalSaveData(nbt);
        if (nbt.contains("Owner")) { setHired(nbt.getBoolean("Hired"), nbt.getUUID("Owner")); }
        ListNBT list = nbt.getList("FollowerItems", 10);
        for (int i = 0; i < list.size(); ++i) {
            CompoundNBT itemNbt = list.getCompound(i);
            int slot = itemNbt.getByte("Slot") & 255;
            if (slot < this.followerInventory.getContainerSize()) { this.followerInventory.setItem(slot, ItemStack.of(itemNbt)); }
        }
    }
}
