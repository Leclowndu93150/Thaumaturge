package com.leclowndu93150.thaumaturge.content.aspect;

import com.leclowndu93150.thaumaturge.api.aspect.AspectInstance;
import com.leclowndu93150.thaumaturge.api.aspect.AspectList;
import com.leclowndu93150.thaumaturge.api.aspect.IAspectIndex;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

final class RecipeAspectDerivation {
    private static final float INGREDIENT_SCALE = 0.75f;

    private RecipeAspectDerivation() {}

    static AspectList fromIngredients(List<Ingredient> ingredients, int outputCount, IAspectIndex partial) {
        AspectList accumulator = AspectList.EMPTY;
        for (Ingredient ingredient : ingredients) {
            ItemStack representative = cheapest(ingredient, partial);
            if (representative.isEmpty()) {
                continue;
            }
            for (AspectInstance entry : partial.of(representative).entries()) {
                accumulator = accumulator.add(entry);
            }
        }
        return scale(accumulator, outputCount);
    }

    static AspectList scale(AspectList accumulator, int outputCount) {
        int count = Math.max(1, outputCount);
        List<AspectInstance> scaled = new ArrayList<>(accumulator.size());
        for (AspectInstance entry : accumulator.entries()) {
            float value = entry.amount() * INGREDIENT_SCALE / count;
            int rounded = value >= INGREDIENT_SCALE && value < 1.0f ? 1 : (int) value;
            if (rounded > 0) {
                scaled.add(new AspectInstance(entry.aspect(), rounded));
            }
        }
        return AspectList.ofEntries(scaled);
    }

    static AspectList drain(AspectList recipeAspects, int outputCount) {
        int count = Math.max(1, outputCount);
        AspectList out = AspectList.EMPTY;
        for (AspectInstance entry : recipeAspects.entries()) {
            int amount = (int) (Math.sqrt(entry.amount()) / count);
            if (amount > 0) {
                out = out.add(entry.aspect(), amount);
            }
        }
        return out;
    }

    /** The item that stands for an ingredient: its lowest id, whatever order a tag lists its members in. */
    static ItemStack representativeStack(Ingredient ingredient) {
        return alternatives(ingredient).findFirst().orElse(ItemStack.EMPTY);
    }

    /** The item an ingredient is valued as: the one with the fewest aspects among those that have any, then the lowest id. */
    static ItemStack cheapest(Ingredient ingredient, IAspectIndex partial) {
        return alternatives(ingredient)
                .filter(stack -> !partial.of(stack).isEmpty())
                .min(Comparator.comparingInt(stack -> partial.of(stack).totalAmount()))
                .orElse(ItemStack.EMPTY);
    }

    private static Stream<ItemStack> alternatives(Ingredient ingredient) {
        return Arrays.stream(ingredient.getItems())
                .filter(stack -> !stack.isEmpty())
                .sorted(Comparator.comparing(stack -> BuiltInRegistries.ITEM.getKey(stack.getItem())))
                .map(stack -> stack.copyWithCount(1));
    }
}
