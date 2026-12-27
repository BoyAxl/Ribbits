package com.yungnickyoung.minecraft.ribbits.yungsapi.world.structure.targetselector;

import com.yungnickyoung.minecraft.ribbits.yungsapi.world.structure.jigsaw.PieceEntry;
import com.yungnickyoung.minecraft.ribbits.yungsapi.world.structure.context.StructureContext;

import java.util.List;

/**
 * A serializable class used for selecting a list of {@link PieceEntry}s during world generation.
 */
public abstract class StructureTargetSelector {
    abstract public StructureTargetSelectorType<?> type();
    abstract public List<PieceEntry> apply(StructureContext ctx);
}
