package com.yungnickyoung.minecraft.ribbits.module;

import com.mojang.serialization.MapCodec;
import com.yungnickyoung.minecraft.ribbits.RibbitsCommon;
import com.yungnickyoung.minecraft.ribbits.world.processor.BlockReplaceProcessor;
import com.yungnickyoung.minecraft.ribbits.world.processor.BrewingStandProcessor;
import com.yungnickyoung.minecraft.ribbits.world.processor.LapisBlockProcessor;
import com.yungnickyoung.minecraft.ribbits.world.processor.LilyPadCleanupProcessor;
import com.yungnickyoung.minecraft.ribbits.world.processor.PillarProcessor;
import com.yungnickyoung.minecraft.ribbits.world.processor.PodzolProcessor;
import com.yungnickyoung.minecraft.ribbits.world.processor.WarpedNyliumProcessor;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;

public class StructureProcessorTypeModule {
    public static void init() {
        register("pillar_processor", PillarProcessor.CODEC);
        register("podzol_processor", PodzolProcessor.CODEC);
        register("warped_nylium_processor", WarpedNyliumProcessor.CODEC);
        register("block_replace_processor", BlockReplaceProcessor.CODEC);
        register("lapis_block_processor", LapisBlockProcessor.CODEC);
        register("brewing_stand_processor", BrewingStandProcessor.CODEC);
        register("lily_pad_cleanup_processor", LilyPadCleanupProcessor.CODEC);
    }

    private static void register(String name, MapCodec<? extends StructureProcessor> codec) {
        Registry.register(BuiltInRegistries.STRUCTURE_PROCESSOR, RibbitsCommon.id(name), codec);
    }
}
