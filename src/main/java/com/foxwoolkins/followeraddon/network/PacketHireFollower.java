package com.foxwoolkins.followeraddon.network;

import com.foxwoolkins.followeraddon.entity.FollowerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.fml.network.NetworkEvent;
import java.util.function.Supplier;

public class PacketHireFollower {
    private final int entityId;
    private final boolean hire;

    public PacketHireFollower(int entityId, boolean hire) {
        this.entityId = entityId;
        this.hire = hire;
    }

    public static void encode(PacketHireFollower msg, PacketBuffer buf) {
        buf.writeInt(msg.entityId);
        buf.writeBoolean(msg.hire);
    }

    public static PacketHireFollower decode(PacketBuffer buf) {
        return new PacketHireFollower(buf.readInt(), buf.readBoolean());
    }

    public static void handle(PacketHireFollower msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayerEntity player = ctx.get().getSender();
            if (player != null && msg.hire) {
                Entity entity = player.level.getEntity(msg.entityId);
                if (entity instanceof FollowerEntity) {
                    ((FollowerEntity) entity).setHired(true, player.getUUID());
                }
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
