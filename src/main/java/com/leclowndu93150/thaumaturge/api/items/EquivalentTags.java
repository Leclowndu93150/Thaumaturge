package com.leclowndu93150.thaumaturge.api.items;

import java.util.List;
import java.util.Set;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

final class EquivalentTags {
    private static final String COMMON = "c";
    private static final char SEPARATOR = '/';
    private static final Set<String> UNRELATED_GROUPS = Set.of(
            "armors",
            "dyed",
            "enchantables",
            "hidden_from_recipe_viewers",
            "player_workstations",
            "villager_job_sites");
    private static final Set<TagKey<Item>> VANILLA = Set.of(
            ItemTags.COALS,
            ItemTags.LEAVES,
            ItemTags.LOGS,
            ItemTags.PLANKS,
            ItemTags.SAPLINGS,
            ItemTags.TERRACOTTA,
            ItemTags.WOODEN_SLABS,
            ItemTags.WOODEN_STAIRS,
            ItemTags.WOOL);

    private EquivalentTags() {}

    static boolean shared(ItemStack reference, ItemStack candidate) {
        List<TagKey<Item>> tags =
                reference.typeHolder().tags().filter(EquivalentTags::isInterchangeable).toList();
        return tags.stream()
                .filter(tag -> tags.stream().noneMatch(other -> isNarrower(other, tag)))
                .anyMatch(candidate::is);
    }

    private static boolean isInterchangeable(TagKey<Item> tag) {
        if (!tag.location().getNamespace().equals(COMMON)) {
            return VANILLA.contains(tag);
        }
        return !UNRELATED_GROUPS.contains(tag.location().getPath().split("/", 2)[0]);
    }

    private static boolean isNarrower(TagKey<Item> tag, TagKey<Item> than) {
        return tag.location().getNamespace().equals(than.location().getNamespace())
                && tag.location().getPath().startsWith(than.location().getPath() + SEPARATOR);
    }
}
