package com.yungnickyoung.minecraft.ribbits.yungsapi.world.structure.action;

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
 * Specifies the type of a specific {@link StructureAction}.
 * This class also serves as the registration hub for StructureAction and their corresponding types.
 */
public interface StructureActionType<C extends StructureAction> {
    /* Utility maps for codecs. Simulates the approach vanilla registries use. */
    Map<Identifier, StructureActionType<?>> ACTION_TYPES_BY_NAME = new HashMap<>();
    Map<StructureActionType<?>, Identifier> NAME_BY_ACTION_TYPES = new HashMap<>();

    /* Codecs */
    Codec<StructureActionType<?>> ACTION_TYPE_CODEC = Identifier.CODEC
            .flatXmap(
                    Identifier -> Optional.ofNullable(ACTION_TYPES_BY_NAME.get(Identifier))
                            .map(DataResult::success)
                            .orElseGet(() -> DataResult.error(() -> "Unknown structure action type: " + Identifier)),
                    actionType -> Optional.of(NAME_BY_ACTION_TYPES.get(actionType))
                            .map(DataResult::success)
                            .orElseGet(() -> DataResult.error(() -> "No ID found for structure action type " + actionType + ". Is it registered?")));

    Codec<StructureAction> ACTION_CODEC = StructureActionType.ACTION_TYPE_CODEC
            .dispatch("type", StructureAction::type, StructureActionType::codec);

    /* Types. Add any new types here! */
    StructureActionType<TransformAction> TRANSFORM = register("transform", TransformAction.CODEC);

    /**
     * Utility method for registering StructureActionTypes.
     */
    static <C extends StructureAction> StructureActionType<C> register(Identifier Identifier, MapCodec<C> codec) {
        StructureActionType<C> actionType = () -> codec;
        ACTION_TYPES_BY_NAME.put(Identifier, actionType);
        NAME_BY_ACTION_TYPES.put(actionType, Identifier);
        return actionType;
    }

    /**
     * Registers a built-in type. Chunks saved by Ribbits for 26.1.x reference it under the yungsapi namespace.
     */
    private static <C extends StructureAction> StructureActionType<C> register(String id, MapCodec<C> codec) {
        StructureActionType<C> type = register(RibbitsCommon.id(id), codec);
        ACTION_TYPES_BY_NAME.put(StructureModule.legacyId(id), type);
        return type;
    }

    /**
     * Supplies the codec for the {@link StructureAction} corresponding to this StructureActionTypes.
     */
    MapCodec<C> codec();
}
