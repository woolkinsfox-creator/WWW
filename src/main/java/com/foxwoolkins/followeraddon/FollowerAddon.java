package com.foxwoolkins.followeraddon;

import com.foxwoolkins.followeraddon.client.ClientSetup;
import com.foxwoolkins.followeraddon.entity.FollowerEntity;
import com.foxwoolkins.followeraddon.init.ModContainers;
import com.foxwoolkins.followeraddon.init.ModEntities;
import com.foxwoolkins.followeraddon.init.ModItems;
import com.foxwoolkins.followeraddon.network.PacketHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(FollowerAddon.MOD_ID)
public class FollowerAddon {
    public static final String MOD_ID = "followeraddon";

    public FollowerAddon() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(bus);
        ModEntities.ENTITIES.register(bus);
        ModContainers.CONTAINERS.register(bus);
        bus.addListener(this::setup);
        bus.addListener(this::registerAttributes);
        bus.addListener(ClientSetup::init);
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void setup(final FMLCommonSetupEvent event) {
        PacketHandler.register();
    }

    private void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.FOLLOWER.get(), FollowerEntity.createFollowerAttributes().build());
    }
}
