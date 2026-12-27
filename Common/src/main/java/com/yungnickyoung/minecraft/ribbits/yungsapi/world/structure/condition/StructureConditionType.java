package com.yungnickyoung.minecraft.ribbits.yungsapi.world.structure.condition;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.yungnickyoung.minecraft.ribbits.module.StructureModule;
import com.yungnickyoung.minecraft.ribbits.RibbitsCommon;
import net.minecraft.resources.Identifier;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Specifies the type of a specific {@link StructureCondition}.
 * This class also serves as the registration hub for StructureConditions and their corresponding types.
 */
public interface StructureConditionType<C extends StructureCondition> {
    /* Utility maps for codecs. Simulates the approach vanilla registries use. */
    Map<Identifier, StructureConditionType<?>> CONDITION_TYPES_BY_NAME = new HashMap<>();
    Map<StructureConditionType<?>, Identifier> NAME_BY_CONDITION_TYPES = new HashMap<>();

    /* Codecs */
    Codec<StructureConditionType<?>> CONDITION_TYPE_CODEC = Identifier.CODEC
            .flatXmap(
                    identifier -> Optional.ofNullable(CONDITION_TYPES_BY_NAME.get(identifier))
                            .map(DataResult::success)
                            .orElseGet(() -> DataResult.error(() -> "Unknown condition type: " + identifier)),
                    conditionType -> Optional.of(NAME_BY_CONDITION_TYPES.get(conditionType))
                            .map(DataResult::success)
                            .orElseGet(() -> DataResult.error(() -> "No ID found for condition type " + conditionType + ". Is it registered?")));

    Codec<StructureCondition> CONDITION_CODEC = StructureConditionType.CONDITION_TYPE_CODEC
            .dispatch("type", StructureCondition::type, StructureConditionType::codec);

    /* Types. Add any new types here! */
    StructureConditionType<AlwaysTrueCondition> ALWAYS_TRUE = register("always_true", AlwaysTrueCondition.CODEC);
    StructureConditionType<NotCondition> NOT = register("not", NotCondition.CODEC);
    StructureConditionType<PieceInRangeCondition> PIECE_IN_RANGE = register("piece_in_range", PieceInRangeCondition.CODEC);

    /**
     * Utility method for registering StructureConditionTypes.
     */
    static <C extends StructureCondition> StructureConditionType<C> register(Identifier identifier, MapCodec<C> codec) {
        StructureConditionType<C> conditionType = () -> codec;
        CONDITION_TYPES_BY_NAME.put(identifier, conditionType);
        NAME_BY_CONDITION_TYPES.put(conditionType, identifier);
        return conditionType;
    }

    /**
     * Registers a built-in type. Chunks saved by Ribbits for 26.1.x reference it under the yungsapi namespace.
     */
    private static <C extends StructureCondition> StructureConditionType<C> register(String id, MapCodec<C> codec) {
        StructureConditionType<C> type = register(RibbitsCommon.id(id), codec);
        CONDITION_TYPES_BY_NAME.put(StructureModule.legacyId(id), type);
        return type;
    }

    /**
     * Supplies the codec for the {@link StructureCondition} corresponding to this StructureConditionType.
     */
    MapCodec<C> codec();
}
