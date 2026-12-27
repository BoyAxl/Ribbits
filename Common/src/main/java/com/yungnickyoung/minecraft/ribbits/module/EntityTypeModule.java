package com.yungnickyoung.minecraft.ribbits.module;

import com.yungnickyoung.minecraft.ribbits.RibbitsCommon;
import com.yungnickyoung.minecraft.ribbits.entity.RibbitEntity;
import com.yungnickyoung.minecraft.ribbits.platform.PlatformHelper;
import com.yungnickyoung.minecraft.ribbits.util.RegisterHelper;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

import java.util.function.Supplier;

public class EntityTypeModule {
    public static final Supplier<EntityType<RibbitEntity>> RIBBIT = RegisterHelper.register(BuiltInRegistries.ENTITY_TYPE, "ribbit", () ->
            EntityType.Builder
                    .of(RibbitEntity::new, MobCategory.CREATURE)
                    .sized(0.5f, 0.75f)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, RibbitsCommon.id("ribbit"))));

    public static void init() {
        PlatformHelper.registerEntityAttributes(RIBBIT.get(), RibbitEntity.createRibbitAttributes());
    }
}
