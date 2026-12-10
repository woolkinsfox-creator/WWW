package com.foxwoolkins.followeraddon.network;

import com.foxwoolkins.followeraddon.FollowerAddon;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.network.NetworkRegistry;
import net.minecraftforge.fml.network.simple.SimpleChannel;

public class PacketHandler {
    private static final String PROTOCOL = "1";
    public static final SimpleChannel INSTANCE = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(FollowerAddon.MOD_ID, "main"),
            () -> PROTOCOL, PROTOCOL::equals, PROTOCOL::equals
    );

    public static void register() {
        int id = 0;
        INSTANCE.registerMessage(id++, PacketHireFollower.class, PacketHireFollower::encode, PacketHireFollower::decode, PacketHireFollower::handle);
    }
}
