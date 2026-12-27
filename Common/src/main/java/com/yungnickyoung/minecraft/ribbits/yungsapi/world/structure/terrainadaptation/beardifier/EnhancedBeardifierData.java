package com.yungnickyoung.minecraft.ribbits.yungsapi.world.structure.terrainadaptation.beardifier;

import com.yungnickyoung.minecraft.ribbits.mixin.mixins.yungsapi.BeardifierMixin;

import java.util.List;

/**
 * Utility interface for use with {@link BeardifierMixin}.
 */
public interface EnhancedBeardifierData {
    List<EnhancedBeardifierRigid> ribbits$getEnhancedPieces();

    List<EnhancedJigsawJunction> ribbits$getEnhancedJunctions();

    void ribbits$setEnhancedData(List<EnhancedBeardifierRigid> pieces, List<EnhancedJigsawJunction> junctions);
}
