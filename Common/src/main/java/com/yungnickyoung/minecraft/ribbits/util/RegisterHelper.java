package com.yungnickyoung.minecraft.ribbits.util;

import com.yungnickyoung.minecraft.ribbits.RibbitsCommon;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class RegisterHelper {
    public static Identifier id(String name) {
        return Identifier.fromNamespaceAndPath(RibbitsCommon.MOD_ID, name);
    }

    public static ResourceKey<Block> blockKey(String name) {
        return ResourceKey.create(Registries.BLOCK, id(name));
    }

    public static ResourceKey<Item> itemKey(String name) {
        return ResourceKey.create(Registries.ITEM, id(name));
    }

    public static <T, R extends T> Supplier<R> register(Registry<T> registry, String name, Supplier<R> factory) {
        R value = Registry.register(registry, id(name), factory.get());
        return () -> value;
    }

    public static Supplier<Block> block(String name, Supplier<Block> factory) {
        return register(BuiltInRegistries.BLOCK, name, factory);
    }

    public static Supplier<Block> blockWithItem(String name, Supplier<Block> factory) {
        return blockWithItem(name, factory, UnaryOperator.identity());
    }

    public static Supplier<Block> blockWithItem(String name, Supplier<Block> factory, UnaryOperator<Item.Properties> itemProperties) {
        Supplier<Block> block = block(name, factory);
        item(name, () -> new BlockItem(block.get(), itemProperties.apply(new Item.Properties().setId(itemKey(name)).useBlockDescriptionPrefix())));
        return block;
    }

    public static Supplier<Item> item(String name, Supplier<Item> factory) {
        return register(BuiltInRegistries.ITEM, name, factory);
    }
}
