package com.yungnickyoung.minecraft.ribbits.module;

import com.yungnickyoung.minecraft.ribbits.RibbitsCommon;
import com.yungnickyoung.minecraft.ribbits.yungsapi.world.structure.YungJigsawStructure;
import com.yungnickyoung.minecraft.ribbits.yungsapi.world.structure.jigsaw.element.YungJigsawSinglePoolElement;
import com.yungnickyoung.minecraft.ribbits.yungsapi.world.structure.placement.EnhancedRandomSpread;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacementType;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElementType;

/**
 * Registers the subset of YUNG's API worldgen that Ribbit villages rely on.
 * It lives under the ribbits namespace so it can coexist with YUNG's API itself.
 */
public class StructureModule {
    public static final StructureType<YungJigsawStructure> YUNG_JIGSAW = () -> YungJigsawStructure.CODEC;
    public static final StructurePoolElementType<YungJigsawSinglePoolElement> YUNG_SINGLE_ELEMENT = () -> YungJigsawSinglePoolElement.CODEC;
    public static final StructurePlacementType<EnhancedRandomSpread> ENHANCED_RANDOM_SPREAD = () -> EnhancedRandomSpread.CODEC;

    public static void init() {
        Registry.register(BuiltInRegistries.STRUCTURE_TYPE, RibbitsCommon.id("yung_jigsaw"), YUNG_JIGSAW);
        Registry.register(BuiltInRegistries.STRUCTURE_POOL_ELEMENT, RibbitsCommon.id("yung_single_element"), YUNG_SINGLE_ELEMENT);
        Registry.register(BuiltInRegistries.STRUCTURE_PLACEMENT, RibbitsCommon.id("enhanced_random_spread"), ENHANCED_RANDOM_SPREAD);
    }

    /**
     * The id used by Ribbits for 26.1.x, where these types came from YUNG's API.
     */
    public static Identifier legacyId(String path) {
        return Identifier.fromNamespaceAndPath("yungsapi", path);
    }
}
