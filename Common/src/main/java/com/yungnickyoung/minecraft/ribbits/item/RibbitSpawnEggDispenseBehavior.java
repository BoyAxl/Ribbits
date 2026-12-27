package com.yungnickyoung.minecraft.ribbits.item;

import com.mojang.serialization.MapCodec;
import com.yungnickyoung.minecraft.ribbits.RibbitsCommon;
import com.yungnickyoung.minecraft.ribbits.entity.RibbitEntity;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.gameevent.GameEvent;

public class RibbitSpawnEggDispenseBehavior implements DispenseBehavior {
    public static final MapCodec<RibbitSpawnEggDispenseBehavior> MAP_CODEC = MapCodec.unit(new RibbitSpawnEggDispenseBehavior());

    @Override
    public DispenseResult execute(BlockSource source, ItemStack stack) {
        if (!(stack.getItem() instanceof RibbitSpawnEggItem item)) return DispenseResult.failure();

        Direction dir = source.state().getValue(DispenserBlock.FACING);

        RibbitEntity ribbit;
        try {
            ribbit = (RibbitEntity) item.getRibbitType().spawn(source.level(), stack, null,
                    source.pos().relative(dir), EntitySpawnReason.DISPENSER,
                    dir != Direction.UP, false);
        } catch (Exception e) {
            RibbitsCommon.LOGGER.error("Error dispensing Ribbit spawn egg at {}", source.pos(), e);
            return DispenseResult.failure();
        }

        if (ribbit == null) return DispenseResult.failure();

        item.applyRibbitData(ribbit);
        stack.shrink(1);
        source.level().gameEvent(null, GameEvent.ENTITY_PLACE, source.pos());
        return DispenseResult.success(stack);
    }

    @Override
    public MapCodec<RibbitSpawnEggDispenseBehavior> codec() {
        return MAP_CODEC;
    }
}
