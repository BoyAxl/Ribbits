package com.yungnickyoung.minecraft.ribbits.module;

import com.yungnickyoung.minecraft.ribbits.RibbitsCommon;
import com.yungnickyoung.minecraft.ribbits.world.feature.RibbitsVegetationBlockFeature;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

public class FeatureModule {
    public static void init() {
        Registry.register(BuiltInRegistries.FEATURE_TYPE, RibbitsCommon.id("vegetation_block_feature"), RibbitsVegetationBlockFeature.CODEC);
    }
}
