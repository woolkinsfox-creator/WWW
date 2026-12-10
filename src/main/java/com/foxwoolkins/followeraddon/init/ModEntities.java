package com.foxwoolkins.followeraddon.init;

import com.foxwoolkins.followeraddon.FollowerAddon;
import com.foxwoolkins.followeraddon.entity.FollowerEntity;
import net.minecraft.entity.EntityClassification;
import net.minecraft.entity.EntityType;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITIES, FollowerAddon.MOD_ID);
    public static final RegistryObject<EntityType<FollowerEntity>> FOLLOWER = ENTITIES.register("follower",
            () -> EntityType.Builder.of(FollowerEntity::new, EntityClassification.CREATURE)
                    .sized(0.6F, 1.8F)
                    .build(new ResourceLocation(FollowerAddon.MOD_ID, "follower").toString()));
}
