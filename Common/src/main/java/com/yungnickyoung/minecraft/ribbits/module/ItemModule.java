package com.yungnickyoung.minecraft.ribbits.module;

import com.yungnickyoung.minecraft.ribbits.item.MaracaItem;
import com.yungnickyoung.minecraft.ribbits.item.RibbitSpawnEggDispenseBehavior;
import com.yungnickyoung.minecraft.ribbits.item.RibbitSpawnEggItem;
import com.yungnickyoung.minecraft.ribbits.util.RegisterHelper;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PlaceOnFluidBlockItem;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.List;
import java.util.function.Supplier;

public class ItemModule {
    private static final ResourceKey<List<DispenseBehavior>> RIBBIT_SPAWN_EGG_DISPENSE_BEHAVIOR =
            ResourceKey.create(Registries.DISPENSE_BEHAVIOR, RegisterHelper.id("ribbit_spawn_egg"));

    public static final Supplier<Item> GIANT_LILYPAD = RegisterHelper.item("giant_lilypad", () -> new PlaceOnFluidBlockItem(
            BlockModule.GIANT_LILYPAD.get(),
            new Item.Properties().setId(RegisterHelper.itemKey("giant_lilypad")).useBlockDescriptionPrefix()
                    .compostable(ContextIntProviders.COMPOSTABLE_MEDIUM)
    ));

    public static final Supplier<Item> RIBBIT_NITWIT_SPAWN_EGG = RegisterHelper.item("ribbit_nitwit_spawn_egg",
            () -> new RibbitSpawnEggItem(RibbitProfessionModule.NITWIT,
                    new Item.Properties().setId(RegisterHelper.itemKey("ribbit_nitwit_spawn_egg")).dispensed(RIBBIT_SPAWN_EGG_DISPENSE_BEHAVIOR)
            )
    );

    public static final Supplier<Item> RIBBIT_FISHERMAN_SPAWN_EGG = RegisterHelper.item("ribbit_fisherman_spawn_egg",
            () -> new RibbitSpawnEggItem(RibbitProfessionModule.FISHERMAN,
                    new Item.Properties().setId(RegisterHelper.itemKey("ribbit_fisherman_spawn_egg")).dispensed(RIBBIT_SPAWN_EGG_DISPENSE_BEHAVIOR)
            )
    );

    public static final Supplier<Item> RIBBIT_GARDENER_SPAWN_EGG = RegisterHelper.item("ribbit_gardener_spawn_egg",
            () -> new RibbitSpawnEggItem(RibbitProfessionModule.GARDENER,
                    new Item.Properties().setId(RegisterHelper.itemKey("ribbit_gardener_spawn_egg")).dispensed(RIBBIT_SPAWN_EGG_DISPENSE_BEHAVIOR)
            )
    );

    public static final Supplier<Item> RIBBIT_MERCHANT_SPAWN_EGG = RegisterHelper.item("ribbit_merchant_spawn_egg",
            () -> new RibbitSpawnEggItem(RibbitProfessionModule.MERCHANT,
                    new Item.Properties().setId(RegisterHelper.itemKey("ribbit_merchant_spawn_egg")).dispensed(RIBBIT_SPAWN_EGG_DISPENSE_BEHAVIOR)
            )
    );

    public static final Supplier<Item> RIBBIT_SORCERER_SPAWN_EGG = RegisterHelper.item("ribbit_sorcerer_spawn_egg",
            () -> new RibbitSpawnEggItem(RibbitProfessionModule.SORCERER,
                    new Item.Properties().setId(RegisterHelper.itemKey("ribbit_sorcerer_spawn_egg")).dispensed(RIBBIT_SPAWN_EGG_DISPENSE_BEHAVIOR)
            )
    );

    public static final Supplier<Item> MARACA = RegisterHelper.item("maraca", () -> new MaracaItem(
            new Item.Properties().stacksTo(1).setId(RegisterHelper.itemKey("maraca"))
    ));

    public static void init() {
        RegisterHelper.register(BuiltInRegistries.DISPENSE_BEHAVIOR_TYPE, "spawn_ribbit", () -> RibbitSpawnEggDispenseBehavior.MAP_CODEC);
    }
}
