package com.yungnickyoung.minecraft.ribbits.mixin.mixins.yungsapi;

import com.yungnickyoung.minecraft.ribbits.yungsapi.world.structure.YungJigsawStructure;
import com.yungnickyoung.minecraft.ribbits.yungsapi.world.structure.terrainadaptation.adaptations.EnhancedTerrainAdaptation;
import com.yungnickyoung.minecraft.ribbits.yungsapi.world.structure.terrainadaptation.beardifier.EnhancedBeardifierData;
import com.yungnickyoung.minecraft.ribbits.yungsapi.world.structure.terrainadaptation.beardifier.EnhancedBeardifierHelper;
import com.yungnickyoung.minecraft.ribbits.yungsapi.world.structure.terrainadaptation.beardifier.EnhancedBeardifierRigid;
import com.yungnickyoung.minecraft.ribbits.yungsapi.world.structure.terrainadaptation.beardifier.EnhancedJigsawJunction;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.levelgen.Beardifier;
import net.minecraft.world.level.levelgen.densityfunction.DensityBuffer;
import net.minecraft.world.level.levelgen.densityfunction.DensityVolume;
import net.minecraft.world.level.levelgen.densityfunction.SamplerContext;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

/**
 * Injects behavior required for using {@link EnhancedTerrainAdaptation} with {@link YungJigsawStructure}.
 * Runs after the default priority so the data survives other mods (such as YUNG's API) replacing the Beardifier.
 */
@Mixin(value = Beardifier.class, priority = 1500)
public abstract class BeardifierMixin implements EnhancedBeardifierData {
    /**
     * Both lists stay null unless a structure with enhanced terrain adaptation is nearby.
     */
    @Unique
    @Nullable
    private List<EnhancedBeardifierRigid> ribbits$enhancedPieces;

    @Unique
    @Nullable
    private List<EnhancedJigsawJunction> ribbits$enhancedJunctions;

    @Inject(method = "forStructuresInChunk", at = @At("RETURN"), cancellable = true)
    private static void ribbits$supportCustomTerrainAdaptations(StructureManager structureManager, ChunkPos chunkPos, CallbackInfoReturnable<Beardifier> cir) {
        cir.setReturnValue(EnhancedBeardifierHelper.forStructuresInChunk(structureManager, chunkPos, cir.getReturnValue()));
    }

    /**
     * Vanilla only visits the blocks near its own adapted structures, so the enhanced density is added on top for the whole volume.
     */
    @Inject(method = "sampleVolume", at = @At("RETURN"))
    private void ribbits$sampleVolume(SamplerContext context, DensityBuffer outputBuffer, DensityVolume volume, CallbackInfo ci) {
        if (this.ribbits$enhancedPieces == null || this.ribbits$enhancedJunctions == null) return;

        for (int z = 0; z < volume.sizeZ(); z++) {
            for (int x = 0; x < volume.sizeX(); x++) {
                for (int y = 0; y < volume.sizeY(); y++) {
                    int index = volume.indexUnchecked(x, y, z);
                    outputBuffer.set(index, (float) EnhancedBeardifierHelper.computeDensity(
                            volume.blockX(x), volume.blockY(y), volume.blockZ(z), outputBuffer.get(index), this));
                }
            }
        }
    }

    @Inject(method = "sampleValue", at = @At("RETURN"), cancellable = true)
    private void ribbits$sampleValue(SamplerContext context, int blockX, int blockY, int blockZ, CallbackInfoReturnable<Float> cir) {
        if (this.ribbits$enhancedPieces != null && this.ribbits$enhancedJunctions != null) {
            cir.setReturnValue((float) EnhancedBeardifierHelper.computeDensity(blockX, blockY, blockZ, cir.getReturnValue(), this));
        }
    }

    @Override
    public List<EnhancedBeardifierRigid> ribbits$getEnhancedPieces() {
        return this.ribbits$enhancedPieces;
    }

    @Override
    public List<EnhancedJigsawJunction> ribbits$getEnhancedJunctions() {
        return this.ribbits$enhancedJunctions;
    }

    @Override
    public void ribbits$setEnhancedData(List<EnhancedBeardifierRigid> pieces, List<EnhancedJigsawJunction> junctions) {
        this.ribbits$enhancedPieces = pieces;
        this.ribbits$enhancedJunctions = junctions;
    }
}
