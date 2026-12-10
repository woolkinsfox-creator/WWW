package com.foxwoolkins.followeraddon.init;

import com.foxwoolkins.followeraddon.FollowerAddon;
import com.foxwoolkins.followeraddon.inventory.FollowerInventoryContainer;
import net.minecraft.inventory.container.ContainerType;
import net.minecraftforge.common.extensions.IForgeContainerType;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModContainers {
    public static final DeferredRegister<ContainerType<?>> CONTAINERS = DeferredRegister.create(ForgeRegistries.CONTAINERS, FollowerAddon.MOD_ID);
    public static final RegistryObject<ContainerType<FollowerInventoryContainer>> FOLLOWER_INVENTORY = CONTAINERS.register("follower_inventory",
            () -> IForgeContainerType.create(FollowerInventoryContainer::new));
}
