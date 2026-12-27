package com.yungnickyoung.minecraft.ribbits.mixin.mixins.world;

import com.yungnickyoung.minecraft.ribbits.yungsapi.world.structure.YungJigsawStructure;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.structure.PoolElementStructurePiece;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Trees generate after villages, so without this they can grow through houses and block their doors.
 * Only affects world generation. Saplings grow as usual.
 */
@Mixin(TreeFeature.class)
public abstract class TreeFeatureMixin {
    @Unique
    private static final int ribbits$HOUSE_MARGIN = 4;

    @Unique
    private static final int ribbits$PATH_MARGIN = 1;

    @Inject(method = "place", at = @At("HEAD"), cancellable = true)
    private void ribbits$keepVillagesClear(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin, CallbackInfoReturnable<Boolean> cir) {
        if (!(level instanceof WorldGenRegion region)) return;

        ChunkPos chunkPos = ChunkPos.containing(origin);
        StructureManager structureManager = region.getLevel().structureManager().forWorldGenRegion(region);
        for (StructureStart start : structureManager.startsForStructure(chunkPos.x(), chunkPos.z(), structure -> structure instanceof YungJigsawStructure)) {
            for (StructurePiece piece : start.getPieces()) {
                if (ribbits$isTooClose(piece, origin)) {
                    cir.setReturnValue(false);
                    return;
                }
            }
        }
    }

    @Unique
    private static boolean ribbits$isTooClose(StructurePiece piece, BlockPos origin) {
        boolean isHouse = piece instanceof PoolElementStructurePiece poolPiece
                && poolPiece.getElement().getProjection() == StructureTemplatePool.Projection.RIGID;
        int margin = isHouse ? ribbits$HOUSE_MARGIN : ribbits$PATH_MARGIN;
        return piece.getBoundingBox().intersects(origin.getX() - margin, origin.getZ() - margin, origin.getX() + margin, origin.getZ() + margin);
    }
}
