package com.yungnickyoung.minecraft.ribbits.module;

import com.yungnickyoung.minecraft.ribbits.item.MaracaItem;
import com.yungnickyoung.minecraft.ribbits.item.RibbitSpawnEggDispenseItemBehavior;
import com.yungnickyoung.minecraft.ribbits.item.RibbitSpawnEggItem;
import com.yungnickyoung.minecraft.ribbits.platform.PlatformHelper;
import com.yungnickyoung.minecraft.ribbits.util.RegisterHelper;
import net.minecraft.core.dispenser.DispenseItemBehavior;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PlaceOnWaterBlockItem;
import net.minecraft.world.level.block.DispenserBlock;

import java.util.function.Supplier;

public class ItemModule {
    public static final Supplier<Item> GIANT_LILYPAD = RegisterHelper.item("giant_lilypad", () -> new PlaceOnWaterBlockItem(
            BlockModule.GIANT_LILYPAD.get(),
            new Item.Properties().setId(RegisterHelper.itemKey("giant_lilypad")).useBlockDescriptionPrefix()
    ));

    public static final Supplier<Item> RIBBIT_NITWIT_SPAWN_EGG = RegisterHelper.item("ribbit_nitwit_spawn_egg",
            () -> new RibbitSpawnEggItem(RibbitProfessionModule.NITWIT,
                    new Item.Properties().setId(RegisterHelper.itemKey("ribbit_nitwit_spawn_egg"))
            )
    );

    public static final Supplier<Item> RIBBIT_FISHERMAN_SPAWN_EGG = RegisterHelper.item("ribbit_fisherman_spawn_egg",
            () -> new RibbitSpawnEggItem(RibbitProfessionModule.FISHERMAN,
                    new Item.Properties().setId(RegisterHelper.itemKey("ribbit_fisherman_spawn_egg"))
            )
    );

    public static final Supplier<Item> RIBBIT_GARDENER_SPAWN_EGG = RegisterHelper.item("ribbit_gardener_spawn_egg",
            () -> new RibbitSpawnEggItem(RibbitProfessionModule.GARDENER,
                    new Item.Properties().setId(RegisterHelper.itemKey("ribbit_gardener_spawn_egg"))
            )
    );

    public static final Supplier<Item> RIBBIT_MERCHANT_SPAWN_EGG = RegisterHelper.item("ribbit_merchant_spawn_egg",
            () -> new RibbitSpawnEggItem(RibbitProfessionModule.MERCHANT,
                    new Item.Properties().setId(RegisterHelper.itemKey("ribbit_merchant_spawn_egg"))
            )
    );

    public static final Supplier<Item> RIBBIT_SORCERER_SPAWN_EGG = RegisterHelper.item("ribbit_sorcerer_spawn_egg",
            () -> new RibbitSpawnEggItem(RibbitProfessionModule.SORCERER,
                    new Item.Properties().setId(RegisterHelper.itemKey("ribbit_sorcerer_spawn_egg"))
            )
    );

    public static final Supplier<Item> MARACA = RegisterHelper.item("maraca", () -> new MaracaItem(
            new Item.Properties().stacksTo(1).setId(RegisterHelper.itemKey("maraca"))
    ));

    public static void init() {
        PlatformHelper.addCompostable(BlockModule.SWAMP_DAISY.get().asItem(), 0.65F);
        PlatformHelper.addCompostable(BlockModule.GIANT_LILYPAD.get().asItem(), 0.65F);
        PlatformHelper.addCompostable(BlockModule.UMBRELLA_LEAF.get().asItem(), 0.65F);
        PlatformHelper.addCompostable(BlockModule.TOADSTOOL.get().asItem(), 0.65F);
        PlatformHelper.addCompostable(BlockModule.TOADSTOOL_STEM.get().asItem(), 0.85F);
        PlatformHelper.addCompostable(BlockModule.BROWN_TOADSTOOL.get().asItem(), 0.85F);
        PlatformHelper.addCompostable(BlockModule.RED_TOADSTOOL.get().asItem(), 0.85F);

        DispenseItemBehavior ribbitSpawnEggDispenseItemBehavior = new RibbitSpawnEggDispenseItemBehavior();

        DispenserBlock.registerBehavior(RIBBIT_NITWIT_SPAWN_EGG::get, ribbitSpawnEggDispenseItemBehavior);
        DispenserBlock.registerBehavior(RIBBIT_FISHERMAN_SPAWN_EGG::get, ribbitSpawnEggDispenseItemBehavior);
        DispenserBlock.registerBehavior(RIBBIT_GARDENER_SPAWN_EGG::get, ribbitSpawnEggDispenseItemBehavior);
        DispenserBlock.registerBehavior(RIBBIT_MERCHANT_SPAWN_EGG::get, ribbitSpawnEggDispenseItemBehavior);
        DispenserBlock.registerBehavior(RIBBIT_SORCERER_SPAWN_EGG::get, ribbitSpawnEggDispenseItemBehavior);
    }
}
