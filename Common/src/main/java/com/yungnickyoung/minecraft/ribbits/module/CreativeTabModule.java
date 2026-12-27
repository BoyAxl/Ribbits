package com.yungnickyoung.minecraft.ribbits.module;

import com.yungnickyoung.minecraft.ribbits.platform.PlatformHelper;
import com.yungnickyoung.minecraft.ribbits.util.RegisterHelper;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

import java.util.function.Supplier;

public class CreativeTabModule {
    public static final Supplier<CreativeModeTab> TAB = RegisterHelper.register(BuiltInRegistries.CREATIVE_MODE_TAB, "general", () -> PlatformHelper.creativeTabBuilder()
            .title(Component.translatable("itemGroup.ribbits.general"))
            .icon(() -> new ItemStack(BlockModule.RED_TOADSTOOL.get()))
            .displayItems((parameters, output) -> {
                output.accept(BlockModule.RED_TOADSTOOL.get());
                output.accept(BlockModule.BROWN_TOADSTOOL.get());
                output.accept(BlockModule.TOADSTOOL_STEM.get());
                output.accept(BlockModule.SWAMP_LANTERN.get());
                output.accept(ItemModule.GIANT_LILYPAD.get());
                output.accept(BlockModule.SWAMP_DAISY.get());
                output.accept(BlockModule.TOADSTOOL.get());
                output.accept(BlockModule.UMBRELLA_LEAF.get());
                output.accept(BlockModule.MOSSY_OAK_PLANKS.get());
                output.accept(BlockModule.MOSSY_OAK_PLANKS_STAIRS.get());
                output.accept(BlockModule.MOSSY_OAK_PLANKS_SLAB.get());
                output.accept(BlockModule.MOSSY_OAK_PLANKS_FENCE.get());
                output.accept(BlockModule.MOSSY_OAK_PLANKS_FENCE_GATE.get());
                output.accept(BlockModule.MOSSY_OAK_DOOR.get());
                output.accept(ItemModule.MARACA.get());
                output.accept(ItemModule.RIBBIT_NITWIT_SPAWN_EGG.get());
                output.accept(ItemModule.RIBBIT_FISHERMAN_SPAWN_EGG.get());
                output.accept(ItemModule.RIBBIT_GARDENER_SPAWN_EGG.get());
                output.accept(ItemModule.RIBBIT_MERCHANT_SPAWN_EGG.get());
                output.accept(ItemModule.RIBBIT_SORCERER_SPAWN_EGG.get());
            })
            .build());

    public static void init() {
    }
}
