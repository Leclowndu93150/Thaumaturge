package com.leclowndu93150.thaumaturge.content.aspect;

import com.leclowndu93150.thaumaturge.api.aspect.AspectList;
import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import com.leclowndu93150.thaumaturge.api.aspect.TTAspects;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;

final class EnchantmentAspects {
    private static final int AMOUNT_PER_LEVEL = 3;
    private static final int UNCOMMON_WEIGHT = 5;
    private static final int RARE_WEIGHT = 2;
    private static final int VERY_RARE_WEIGHT = 1;
    private static final int UNCOMMON_MAGIC = 2;
    private static final int RARE_MAGIC = 4;
    private static final int VERY_RARE_MAGIC = 6;
    private static final Map<ResourceKey<Enchantment>, List<ResourceKey<IAspect>>> THEMES = Map.ofEntries(
            Map.entry(Enchantments.AQUA_AFFINITY, List.of(TTAspects.AQUA)),
            Map.entry(Enchantments.BANE_OF_ARTHROPODS, List.of(TTAspects.BESTIA, TTAspects.AVERSIO)),
            Map.entry(Enchantments.BLAST_PROTECTION, List.of(TTAspects.PRAEMUNIO, TTAspects.PERDITIO)),
            Map.entry(Enchantments.EFFICIENCY, List.of(TTAspects.INSTRUMENTUM)),
            Map.entry(Enchantments.FEATHER_FALLING, List.of(TTAspects.VOLATUS)),
            Map.entry(Enchantments.FIRE_ASPECT, List.of(TTAspects.IGNIS, TTAspects.AVERSIO)),
            Map.entry(Enchantments.FIRE_PROTECTION, List.of(TTAspects.PRAEMUNIO, TTAspects.IGNIS)),
            Map.entry(Enchantments.FLAME, List.of(TTAspects.IGNIS)),
            Map.entry(Enchantments.FORTUNE, List.of(TTAspects.DESIDERIUM)),
            Map.entry(Enchantments.INFINITY, List.of(TTAspects.FABRICO)),
            Map.entry(Enchantments.KNOCKBACK, List.of(TTAspects.AER)),
            Map.entry(Enchantments.LOOTING, List.of(TTAspects.DESIDERIUM)),
            Map.entry(Enchantments.POWER, List.of(TTAspects.AVERSIO)),
            Map.entry(Enchantments.PROJECTILE_PROTECTION, List.of(TTAspects.PRAEMUNIO)),
            Map.entry(Enchantments.PROTECTION, List.of(TTAspects.PRAEMUNIO)),
            Map.entry(Enchantments.PUNCH, List.of(TTAspects.AER)),
            Map.entry(Enchantments.RESPIRATION, List.of(TTAspects.AER)),
            Map.entry(Enchantments.SHARPNESS, List.of(TTAspects.AVERSIO)),
            Map.entry(Enchantments.SILK_TOUCH, List.of(TTAspects.PERMUTATIO)),
            Map.entry(Enchantments.THORNS, List.of(TTAspects.AVERSIO)),
            Map.entry(Enchantments.SMITE, List.of(TTAspects.EXANIMIS, TTAspects.AVERSIO)),
            Map.entry(Enchantments.UNBREAKING, List.of(TTAspects.TERRA)),
            Map.entry(Enchantments.DEPTH_STRIDER, List.of(TTAspects.AQUA)),
            Map.entry(Enchantments.LUCK_OF_THE_SEA, List.of(TTAspects.DESIDERIUM)),
            Map.entry(Enchantments.LURE, List.of(TTAspects.BESTIA)),
            Map.entry(Enchantments.FROST_WALKER, List.of(TTAspects.GELUM)),
            Map.entry(Enchantments.MENDING, List.of(TTAspects.FABRICO)));

    private EnchantmentAspects() {}

    static AspectList mergeInto(
            AspectList base, ItemStack stack, Function<ResourceKey<IAspect>, Optional<Holder<IAspect>>> aspects) {
        AspectList result = base;
        int magic = 0;
        for (var entry : EnchantmentHelper.getEnchantmentsForCrafting(stack).entrySet()) {
            Holder<Enchantment> enchantment = entry.getKey();
            int amount = entry.getIntValue() * AMOUNT_PER_LEVEL;
            magic += amount + rarityMagic(enchantment.value().definition().weight());
            List<ResourceKey<IAspect>> theme =
                    enchantment.unwrapKey().map(THEMES::get).orElseGet(List::of);
            for (ResourceKey<IAspect> key : theme) {
                result = raise(result, aspects.apply(key), amount / theme.size());
            }
        }
        return raise(result, aspects.apply(TTAspects.PRAECANTATIO), magic);
    }

    private static int rarityMagic(int weight) {
        if (weight <= VERY_RARE_WEIGHT) {
            return VERY_RARE_MAGIC;
        }
        if (weight <= RARE_WEIGHT) {
            return RARE_MAGIC;
        }
        return weight <= UNCOMMON_WEIGHT ? UNCOMMON_MAGIC : 0;
    }

    private static AspectList raise(AspectList list, Optional<Holder<IAspect>> aspect, int amount) {
        if (aspect.isEmpty() || amount <= 0) {
            return list;
        }
        int capped = Math.min(AspectIndexBuilder.MAX_AMOUNT_PER_ASPECT, amount);
        return list.merge(AspectList.EMPTY.add(aspect.get(), capped));
    }
}
