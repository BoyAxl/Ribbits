package com.yungnickyoung.minecraft.ribbits.module;

import com.yungnickyoung.minecraft.ribbits.block.*;
import com.yungnickyoung.minecraft.ribbits.mixin.mixins.accessor.DoorBlockAccessor;
import com.yungnickyoung.minecraft.ribbits.platform.PlatformHelper;
import com.yungnickyoung.minecraft.ribbits.util.RegisterHelper;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.HugeMushroomBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.function.Supplier;

public class BlockModule {
    public static final Supplier<Block> BROWN_TOADSTOOL = RegisterHelper.blockWithItem("brown_toadstool", () -> new HugeMushroomBlock(
                   BlockBehaviour.Properties
                           .of()
                           .mapColor(MapColor.DIRT)
                           .strength(0.2f)
                           .instrument(NoteBlockInstrument.BASS)
                           .ignitedByLava()
                           .sound(BlockSoundSets.WOOD)
                           .setId(RegisterHelper.blockKey("brown_toadstool"))
        ), properties -> properties.compostable(ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH));

    public static final Supplier<Block> RED_TOADSTOOL = RegisterHelper.blockWithItem("red_toadstool", () -> new HugeMushroomBlock(
                   BlockBehaviour.Properties
                           .of()
                           .mapColor(MapColor.COLOR_RED)
                           .strength(0.2f)
                           .instrument(NoteBlockInstrument.BASS)
                           .ignitedByLava()
                           .sound(BlockSoundSets.WOOD)
                           .setId(RegisterHelper.blockKey("red_toadstool"))
        ), properties -> properties.compostable(ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH));

    public static final Supplier<Block> TOADSTOOL_STEM = RegisterHelper.blockWithItem("toadstool_stem", () -> new HugeMushroomBlock(
                   BlockBehaviour.Properties
                           .of()
                           .mapColor(MapColor.WOOL)
                           .strength(0.2f)
                           .instrument(NoteBlockInstrument.BASS)
                           .ignitedByLava()
                           .sound(BlockSoundSets.WOOD)
                           .setId(RegisterHelper.blockKey("toadstool_stem"))
        ), properties -> properties.compostable(ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH));

    public static final Supplier<Block> SWAMP_LANTERN = RegisterHelper.blockWithItem("swamp_lantern", () -> new SwampLanternBlock(
                   BlockBehaviour.Properties
                           .of()
                           .mapColor(MapColor.METAL)
                           .requiresCorrectToolForDrops()
                           .strength(2.0f)
                           .sound(BlockSoundSets.LANTERN)
                           .lightLevel(_ignored -> 15)
                           .noOcclusion()
                           .pushReaction(PushReaction.POPPED)
                           .setId(RegisterHelper.blockKey("swamp_lantern"))
        ));

    public static final Supplier<Block> GIANT_LILYPAD = RegisterHelper.block("giant_lilypad", () -> new GiantLilyPadBlock(
                BlockBehaviour.Properties
                        .of()
                        .mapColor(MapColor.PLANT)
                        .instabreak()
                        .sound(BlockSoundSets.LILY_PAD)
                        .noOcclusion()
                        .pushReaction(PushReaction.POPPED)
                        .setId(RegisterHelper.blockKey("giant_lilypad"))
        ));

    public static final Supplier<Block> SWAMP_DAISY = RegisterHelper.blockWithItem("swamp_daisy", () -> new SwampDaisyBlock(
                   BlockBehaviour.Properties
                           .of()
                           .mapColor(MapColor.PLANT)
                           .instabreak()
                           .noCollision()
                           .noOcclusion()
                           .sound(BlockSoundSets.BIG_DRIPLEAF)
                           .ignitedByLava()
                           .setId(RegisterHelper.blockKey("swamp_daisy"))
        ), properties -> properties.compostable(ContextIntProviders.COMPOSTABLE_MEDIUM));

    public static final Supplier<Block> TOADSTOOL = RegisterHelper.blockWithItem("toadstool", () -> new ToadstoolBlock(
                   BlockBehaviour.Properties
                           .of()
                           .mapColor(MapColor.PLANT)
                           .instabreak()
                           .noCollision()
                           .sound(BlockSoundSets.SMALL_DRIPLEAF)
                           .ignitedByLava()
                           .setId(RegisterHelper.blockKey("toadstool"))
        ), properties -> properties.compostable(ContextIntProviders.COMPOSTABLE_MEDIUM));

    public static final Supplier<Block> MOSSY_OAK_PLANKS = RegisterHelper.blockWithItem("mossy_oak_planks", () -> new Block(
                   BlockBehaviour.Properties
                           .of()
                           .mapColor(Blocks.OAK_PLANKS.defaultMapColor())
                           .instrument(NoteBlockInstrument.BASS)
                           .strength(2.0f, 3.0f)
                           .sound(BlockSoundSets.WOOD)
                           .ignitedByLava()
                           .setId(RegisterHelper.blockKey("mossy_oak_planks"))
        ), properties -> properties.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS));

    public static final Supplier<Block> MOSSY_OAK_PLANKS_SLAB = RegisterHelper.blockWithItem("mossy_oak_planks_slab", () -> new SlabBlock(mossyOakVariant("mossy_oak_planks_slab")),
            properties -> properties.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_SLABS));

    public static final Supplier<Block> MOSSY_OAK_PLANKS_STAIRS = RegisterHelper.blockWithItem("mossy_oak_planks_stairs", () -> new StairBlock(MOSSY_OAK_PLANKS.get().defaultBlockState(), mossyOakVariant("mossy_oak_planks_stairs")),
            properties -> properties.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS));

    public static final Supplier<Block> MOSSY_OAK_PLANKS_FENCE = RegisterHelper.blockWithItem("mossy_oak_planks_fence", () -> new FenceBlock(mossyOakVariant("mossy_oak_planks_fence")),
            properties -> properties.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS));

    public static final Supplier<Block> MOSSY_OAK_PLANKS_FENCE_GATE = RegisterHelper.blockWithItem("mossy_oak_planks_fence_gate", () -> new FenceGateBlock(WoodType.OAK, mossyOakVariant("mossy_oak_planks_fence_gate")),
            properties -> properties.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS));

    public static final Supplier<Block> MOSSY_OAK_DOOR = RegisterHelper.blockWithItem("mossy_oak_door", () -> DoorBlockAccessor.createDoorBlock(
                    BlockSetType.DEFAULT_WOOD,
                    BlockBehaviour.Properties
                            .of()
                            .mapColor(Blocks.OAK_PLANKS.defaultMapColor())
                            .instrument(NoteBlockInstrument.BASS)
                            .strength(3.0f)
                            .noOcclusion()
                            .ignitedByLava()
                            .pushReaction(PushReaction.POPPED)
                            .sound(BlockSoundSets.WOOD)
                            .setId(RegisterHelper.blockKey("mossy_oak_door"))
        ), properties -> properties.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_ITEMS_LARGE));

    public static final Supplier<Block> UMBRELLA_LEAF = RegisterHelper.blockWithItem("umbrella_leaf", () -> new UmbrellaLeafBlock(
                   BlockBehaviour.Properties
                           .of()
                           .mapColor(MapColor.PLANT)
                           .instabreak()
                           .noCollision()
                           .ignitedByLava()
                           .sound(BlockSoundSets.SMALL_DRIPLEAF)
                           .setId(RegisterHelper.blockKey("umbrella_leaf"))
        ), properties -> properties.compostable(ContextIntProviders.COMPOSTABLE_MEDIUM));

    public static void init() {
        PlatformHelper.setBlockAsFlammable(BlockModule.MOSSY_OAK_PLANKS.get(), 5, 20);
        PlatformHelper.setBlockAsFlammable(BlockModule.MOSSY_OAK_PLANKS_SLAB.get(), 5, 20);
        PlatformHelper.setBlockAsFlammable(BlockModule.MOSSY_OAK_PLANKS_STAIRS.get(), 5, 20);
        PlatformHelper.setBlockAsFlammable(BlockModule.MOSSY_OAK_PLANKS_FENCE.get(), 5, 20);
        PlatformHelper.setBlockAsFlammable(BlockModule.MOSSY_OAK_PLANKS_FENCE_GATE.get(), 5, 20);
        PlatformHelper.setBlockAsFlammable(BlockModule.MOSSY_OAK_DOOR.get(), 5, 20);
        PlatformHelper.setBlockAsFlammable(BlockModule.UMBRELLA_LEAF.get(), 60, 100);
        PlatformHelper.setBlockAsFlammable(BlockModule.SWAMP_DAISY.get(), 60, 100);
    }

    private static BlockBehaviour.Properties mossyOakVariant(String name) {
        return BlockBehaviour.Properties.ofLegacyCopy(MOSSY_OAK_PLANKS.get()).setId(RegisterHelper.blockKey(name));
    }
}
