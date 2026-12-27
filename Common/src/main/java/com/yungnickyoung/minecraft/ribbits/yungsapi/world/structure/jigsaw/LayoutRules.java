package com.yungnickyoung.minecraft.ribbits.yungsapi.world.structure.jigsaw;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.codec.RegistryCodecs;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;

/**
 * Optional rules that keep a jigsaw structure on suitable ground.
 * Pieces from the house and path pools must stay in the structure's biomes and near the start piece's height.
 * If that leaves too few houses or a required house is missing, other layouts are tried on the same site.
 *
 * @param housePool           Pool whose pieces count as houses
 * @param pathPools           Other pools whose pieces must also follow the site limits
 * @param maxHeightDifference Max height difference, in blocks, between a piece and the start piece
 * @param minHouses           Houses a layout needs to be accepted without trying another
 * @param requiredHouses      Names of the houses a layout needs. They get priority from the second attempt on
 * @param maxAttempts         Max layouts to try. If none is accepted, the best one is used
 */
public record LayoutRules(
        Holder<StructureTemplatePool> housePool,
        HolderSet<StructureTemplatePool> pathPools,
        int maxHeightDifference,
        int minHouses,
        List<String> requiredHouses,
        int maxAttempts
) {
    public static final Codec<LayoutRules> CODEC = RecordCodecBuilder.create(builder -> builder
            .group(
                    StructureTemplatePool.CODEC.fieldOf("house_pool").forGetter(LayoutRules::housePool),
                    RegistryCodecs.holderSet(Registries.TEMPLATE_POOL).fieldOf("path_pools").forGetter(LayoutRules::pathPools),
                    ExtraCodecs.NON_NEGATIVE_INT.fieldOf("max_height_difference").forGetter(LayoutRules::maxHeightDifference),
                    ExtraCodecs.NON_NEGATIVE_INT.fieldOf("min_houses").forGetter(LayoutRules::minHouses),
                    Codec.STRING.listOf().optionalFieldOf("required_houses", List.of()).forGetter(LayoutRules::requiredHouses),
                    Codec.intRange(1, 16).fieldOf("max_attempts").forGetter(LayoutRules::maxAttempts))
            .apply(builder, LayoutRules::new));

    public Set<StructurePoolElement> houseElements() {
        Set<StructurePoolElement> elements = Collections.newSetFromMap(new IdentityHashMap<>());
        addElements(this.housePool, elements);
        return elements;
    }

    /**
     * All the elements that must follow the site limits.
     */
    public Set<StructurePoolElement> limitedElements() {
        Set<StructurePoolElement> elements = this.houseElements();
        this.pathPools.forEach(pool -> addElements(pool, elements));
        return elements;
    }

    private static void addElements(Holder<StructureTemplatePool> pool, Set<StructurePoolElement> elements) {
        pool.value().getTemplates().forEach(template -> elements.add(template.getFirst()));
    }
}
