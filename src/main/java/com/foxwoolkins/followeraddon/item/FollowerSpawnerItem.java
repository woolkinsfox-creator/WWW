package com.foxwoolkins.followeraddon.item;
import com.foxwoolkins.followeraddon.entity.FollowerEntity;
import com.foxwoolkins.followeraddon.init.ModEntities;
import forge.net.mca.network.NetworkHandler;
import forge.net.mca.network.s2c.OpenGuiRequest;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
public class FollowerSpawnerItem extends Item {
    public FollowerSpawnerItem(Properties properties) { super(properties); }
    @Override
    public ActionResult use(World world, PlayerEntity player, Hand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!world.isClientSide && player instanceof ServerPlayerEntity) {
            FollowerEntity follower = ModEntities.FOLLOWER.get().create(world);
            if (follower != null) {
                follower.moveTo(player.getX(), player.getY(), player.getZ(), player.yRot, 0.0F);
                world.addFreshEntity(follower);
                NetworkHandler.sendToPlayer(new OpenGuiRequest(OpenGuiRequest.Type.VILLAGER_EDITOR, follower), (ServerPlayerEntity) player);
                if (!player.abilities.instabuild) { stack.shrink(1); }
            }
        }
        return ActionResult.sidedSuccess(stack, world.isClientSide());
    }
}
