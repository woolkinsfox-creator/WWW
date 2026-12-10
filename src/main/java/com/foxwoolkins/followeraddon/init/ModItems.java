package com.foxwoolkins.followeraddon.init;

import com.foxwoolkins.followeraddon.FollowerAddon;
import com.foxwoolkins.followeraddon.item.FollowerSpawnerItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, FollowerAddon.MOD_ID);
    public static final RegistryObject<Item> FOLLOWER_SPAWNER = ITEMS.register("follower_spawner",
            () -> new FollowerSpawnerItem(new Item.Properties().tab(ItemGroup.TAB_MISC).stacksTo(1)));
}
