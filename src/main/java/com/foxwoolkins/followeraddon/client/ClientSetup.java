package com.foxwoolkins.followeraddon.client;

import com.foxwoolkins.followeraddon.client.gui.FollowerInventoryScreen;
import com.foxwoolkins.followeraddon.init.ModContainers;
import com.foxwoolkins.followeraddon.init.ModEntities;
import forge.net.mca.client.render.VillagerEntityMCARenderer;
import net.minecraft.client.gui.ScreenManager;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

public class ClientSetup {
    public static void init(final FMLClientSetupEvent event) {
        RenderingRegistry.registerEntityRenderingHandler(ModEntities.FOLLOWER.get(), VillagerEntityMCARenderer::new);
        ScreenManager.register(ModContainers.FOLLOWER_INVENTORY.get(), FollowerInventoryScreen::new);
    }
}
