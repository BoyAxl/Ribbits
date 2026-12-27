package com.yungnickyoung.minecraft.ribbits.module;

import com.yungnickyoung.minecraft.ribbits.RibbitsCommon;
import com.yungnickyoung.minecraft.ribbits.world.feature.RibbitsVegetationBlockFeature;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

public class FeatureModule {
    public static final RibbitsVegetationBlockFeature RIBBITS_VEGETATION_FEATURE = new RibbitsVegetationBlockFeature();

    public static void init() {
        Registry.register(BuiltInRegistries.FEATURE, RibbitsCommon.id("vegetation_block_feature"), RIBBITS_VEGETATION_FEATURE);
    }
}
