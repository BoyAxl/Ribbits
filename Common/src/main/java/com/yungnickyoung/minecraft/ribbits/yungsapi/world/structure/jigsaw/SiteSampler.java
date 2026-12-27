package com.yungnickyoung.minecraft.ribbits.yungsapi.world.structure.jigsaw;

import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderSet;
import net.minecraft.core.QuartPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure;

/**
 * Samples the terrain a structure is assembled on.
 * Computing heights takes almost all of the assembly time, so they are kept for the other layouts tried on the site.
 */
public class SiteSampler {
    private final Structure.GenerationContext context;
    private final HolderSet<Biome> biomes;
    private final Long2IntOpenHashMap surfaceHeights = new Long2IntOpenHashMap();

    public SiteSampler(Structure.GenerationContext context, HolderSet<Biome> biomes) {
        this.context = context;
        this.biomes = biomes;
    }

    public int getSurfaceHeight(int x, int z) {
        return this.surfaceHeights.computeIfAbsent(ChunkPos.pack(x, z), key -> this.context.chunkGenerator().getFirstFreeHeight(
                x, z, Heightmap.Types.WORLD_SURFACE_WG, this.context.heightAccessor(), this.context.randomState()));
    }

    public boolean isValidBiome(BlockPos pos) {
        return this.biomes.contains(this.context.biomeSource().getNoiseBiome(
                QuartPos.fromBlock(pos.getX()), QuartPos.fromBlock(pos.getY()), QuartPos.fromBlock(pos.getZ()),
                this.context.randomState().sampler()));
    }
}
