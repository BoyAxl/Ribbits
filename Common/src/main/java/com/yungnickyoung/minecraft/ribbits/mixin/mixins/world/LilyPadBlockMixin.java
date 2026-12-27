package com.yungnickyoung.minecraft.ribbits.mixin.mixins.world;

import com.yungnickyoung.minecraft.ribbits.entity.RibbitEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.LilyPadBlock;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.EntityCollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;

/**
 * Lets a swimming Ribbit surface through lily pads, including giant ones, instead of being trapped under them.
 * Ribbits that are out of the water still walk on top.
 */
@Mixin(LilyPadBlock.class)
public abstract class LilyPadBlockMixin extends VegetationBlock {
    private LilyPadBlockMixin(Properties properties) {
        super(properties);
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        VoxelShape shape = super.getCollisionShape(state, level, pos, context);
        if (context instanceof EntityCollisionContext entityContext
                && entityContext.getEntity() instanceof RibbitEntity ribbit
                && ribbit.isInWater()
                && !context.isAbove(shape, pos, true)) {
            return Shapes.empty();
        }

        return shape;
    }
}
