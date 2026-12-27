package com.yungnickyoung.minecraft.ribbits.yungsapi.world.randomize;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.yungnickyoung.minecraft.ribbits.RibbitsCommon;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.List;

/**
 * Describes a set of BlockStates and the probability of each BlockState in the set being chosen.
 * Useful for easily adding random variation to worldgen, especially structures and features.
 */
public class BlockStateRandomizer {
    public static final Codec<BlockStateRandomizer> CODEC = RecordCodecBuilder.create((instance) -> instance
            .group(
                    Entry.CODEC.listOf().fieldOf("entries").forGetter((randomizer) -> randomizer.entries),
                    BlockState.CODEC.fieldOf("defaultBlockState").forGetter((randomizer) -> randomizer.defaultBlockState))
            .apply(instance, BlockStateRandomizer::new));

    /**
     * Map of BlockState to its corresponding probability.
     * The total sum of all the probabilities should not exceed 1.
     */
    private List<Entry> entries = new ArrayList<>();

    /**
     * The default BlockState is used for any leftover probability ranges.
     * For example, if the total sum of all the probabilities of the entries is 0.6, then
     * there is a 0.4 chance of the defaultBlockState being selected.
     */
    private BlockState defaultBlockState = Blocks.AIR.defaultBlockState();

    /**
     * Constructs a new BlockStateRandomizer from a List of BlockStateRandomizer Entries.
     * @param entries List of BlockStateRandomizer Entries
     * @param defaultBlockState The default BlockState
     */
    public BlockStateRandomizer(List<Entry> entries, BlockState defaultBlockState) {
        this.entries = entries;
        this.defaultBlockState = defaultBlockState;
    }

    /**
     * Constructs a new BlockStateRandomizer with only a default BlockState.
     * @param defaultBlockState The default BlockState
     */
    public BlockStateRandomizer(BlockState defaultBlockState) {
        this.defaultBlockState = defaultBlockState;
    }

    /**
     * Adds a BlockState with given chance of being selected.
     * @return The modified BlockStateRandomizer
     */
    public BlockStateRandomizer addBlock(BlockState blockState, float chance) {
        // Abort if BlockState already a part of this randomizer
        if (entries.stream().anyMatch(entry -> entry.blockState.equals(blockState))) {
            RibbitsCommon.LOGGER.warn("WARNING: duplicate block {} added to BlockStateRandomizer!", blockState.toString());
            return this;
        }

        // Attempt to add BlockState to entries
        float currTotal = entries.stream().map(entry -> entry.probability).reduce(Float::sum).orElse(0f);
        float newTotal = currTotal + chance;
        if (newTotal > 1.0F) { // Total probability cannot exceed 1
            RibbitsCommon.LOGGER.warn("WARNING: block {} added to BlockStateRandomizer exceeds max probabiltiy of 1!", blockState.toString());
            return this;
        }
        entries.add(new Entry(blockState, chance));
        return this;
    }

    /**
     * Randomly selects a BlockState from this BlockStateRandomizer.
     * The RandomSource provided should be one used in generation of your structure or feature,
     * to ensure reproducibility for the same world seed.
     */
    public BlockState get(RandomSource randomSource) {
        float target = randomSource.nextFloat();
        float currBottom = 0;

        for (Entry entry : entries) {
            if (currBottom <= target && target < currBottom + entry.probability) {
                return entry.blockState;
            }

            currBottom += entry.probability;
        }

        // No match found
        return this.defaultBlockState;
    }

    /**
     * Represents a BlockState and its corresponding probability of being chosen.
     */
    public static class Entry {
        public static Codec<Entry> CODEC = RecordCodecBuilder.create(instance -> instance
                .group(
                        BlockState.CODEC.fieldOf("blockState").forGetter(entry -> entry.blockState),
                        Codec.floatRange(0.0F, 1.0F).fieldOf("probability").forGetter(entry -> entry.probability))
                .apply(instance, Entry::new));

        public BlockState blockState;
        public float probability;

        public Entry(BlockState blockState, float probability) {
            this.blockState = blockState;
            this.probability = probability;
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof Entry) {
                return this.blockState.equals(((Entry) obj).blockState);
            } else if (obj instanceof BlockState) {
                return this.blockState.equals(obj);
            }
            return false;
        }
    }
}
