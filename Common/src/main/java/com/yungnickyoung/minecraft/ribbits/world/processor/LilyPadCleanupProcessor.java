package com.yungnickyoung.minecraft.ribbits.world.processor;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LilyPadBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

import java.util.List;

/**
 * Removes lily pads left floating when a piece replaces the water below them.
 * Pieces are placed without shape updates, so the pads would otherwise stay on land.
 * Runs in {@link #finalizeProcessing} because terrain-matched positions are not final until then.
 */
public class LilyPadCleanupProcessor implements StructureProcessor {
    public static final LilyPadCleanupProcessor INSTANCE = new LilyPadCleanupProcessor();
    public static final MapCodec<LilyPadCleanupProcessor> CODEC = MapCodec.unit(() -> INSTANCE);

    @Override
    public List<StructureTemplate.StructureBlockInfo> finalizeProcessing(ServerLevelAccessor level,
                                                                         BlockPos jigsawPiecePos,
                                                                         BlockPos jigsawPieceBottomCenterPos,
                                                                         List<StructureTemplate.StructureBlockInfo> originalBlockInfos,
                                                                         List<StructureTemplate.StructureBlockInfo> processedBlockInfos,
                                                                         StructurePlaceSettings structurePlacementData) {
        BoundingBox placementBounds = structurePlacementData.getBoundingBox();

        for (StructureTemplate.StructureBlockInfo blockInfo : processedBlockInfos) {
            if (placementBounds != null && !placementBounds.isInside(blockInfo.pos()) || supportsLilyPad(blockInfo.state())) {
                continue;
            }

            BlockPos above = blockInfo.pos().above();
            if (level.getBlockState(above).getBlock() instanceof LilyPadBlock) {
                level.setBlock(above, Blocks.AIR.defaultBlockState(), Block.UPDATE_CLIENTS);
            }
        }

        return processedBlockInfos;
    }

    private static boolean supportsLilyPad(BlockState state) {
        return state.getFluidState().isSourceOfType(FluidTags.SUPPORTS_LILY_PAD) || state.is(BlockTags.SUPPORTS_LILY_PAD);
    }

    @Override
    public MapCodec<LilyPadCleanupProcessor> codec() {
        return CODEC;
    }
}
