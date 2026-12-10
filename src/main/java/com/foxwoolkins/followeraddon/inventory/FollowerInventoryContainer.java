package com.foxwoolkins.followeraddon.inventory;
import com.foxwoolkins.followeraddon.entity.FollowerEntity;
import com.foxwoolkins.followeraddon.init.ModContainers;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.EquipmentSlotType;
import net.minecraft.inventory.container.Container;
import net.minecraft.inventory.container.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketBuffer;
public class FollowerInventoryContainer extends Container {
    public final FollowerEntity follower;
    private static final EquipmentSlotType[] ARMOR_SLOTS = new EquipmentSlotType[]{EquipmentSlotType.HEAD, EquipmentSlotType.CHEST, EquipmentSlotType.LEGS, EquipmentSlotType.FEET};
    public FollowerInventoryContainer(int id, PlayerInventory playerInv, PacketBuffer data) {
        this(id, playerInv, getEntity(playerInv, data));
    }
    private static FollowerEntity getEntity(PlayerInventory playerInv, PacketBuffer data) {
        Entity e = playerInv.player.level.getEntity(data.readInt());
        return (FollowerEntity) e;
    }
    public FollowerInventoryContainer(int id, PlayerInventory playerInv, FollowerEntity follower) {
        super(ModContainers.FOLLOWER_INVENTORY.get(), id);
        this.follower = follower;
        for (int k = 0; k < 4; ++k) {
            final EquipmentSlotType slotType = ARMOR_SLOTS[k];
            this.addSlot(new Slot(follower.getFollowerInventory(), 35 - k, 8, 8 + k * 18) {
                @Override public int getMaxStackSize() { return 1; }
                @Override public boolean mayPlace(ItemStack stack) { return stack.canEquip(slotType, follower); }
                @Override public ItemStack getItem() { return follower.getItemBySlot(slotType); }
                @Override public void set(ItemStack stack) { follower.setItemSlot(slotType, stack); }
            });
        }
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.addSlot(new Slot(follower.getFollowerInventory(), col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
        for (int col = 0; col < 9; ++col) {
            this.addSlot(new Slot(follower.getFollowerInventory(), col, 8 + col * 18, 142));
        }
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.addSlot(new Slot(playerInv, col + row * 9 + 9, 8 + col * 18, 174 + row * 18));
            }
        }
        for (int col = 0; col < 9; ++col) {
            this.addSlot(new Slot(playerInv, col, 8 + col * 18, 232));
        }
    }
    @Override public boolean stillValid(PlayerEntity player) { return this.follower.isAlive() && this.follower.distanceToSqr(player) < 64.0D; }
    @Override public ItemStack quickMoveStack(PlayerEntity player, int index) { return ItemStack.EMPTY; }
}
