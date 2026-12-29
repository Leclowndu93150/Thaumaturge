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
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

final class RecipeAspectDerivation {
    private static final float INGREDIENT_SCALE = 0.75f;

    private static final Comparator<ResourceLocation> VANILLA_FIRST = Comparator.comparing(
                    (ResourceLocation id) -> !id.getNamespace().equals(ResourceLocation.DEFAULT_NAMESPACE))
            .thenComparing(Comparator.naturalOrder());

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

    static ItemStack representativeStack(Ingredient ingredient) {
        return alternatives(ingredient).findFirst().orElse(ItemStack.EMPTY);
    }

    static ItemStack cheapest(Ingredient ingredient, IAspectIndex partial) {
        return alternatives(ingredient)
                .filter(stack -> !partial.of(stack).isEmpty())
                .min(Comparator.comparingInt(stack -> partial.of(stack).totalAmount()))
                .orElseGet(() -> representativeStack(ingredient));
    }

    static boolean consumesItself(Item item, List<Ingredient> ingredients) {
        return ingredients.stream()
                .anyMatch(ingredient -> !ingredient.isEmpty()
                        && Arrays.stream(ingredient.getItems()).allMatch(stack -> stack.is(item)));
    }

    private static Stream<ItemStack> alternatives(Ingredient ingredient) {
        return Arrays.stream(ingredient.getItems())
                .filter(stack -> !stack.isEmpty())
                .sorted(Comparator.comparing(RecipeAspectDerivation::idOf, VANILLA_FIRST))
                .map(stack -> stack.copyWithCount(1));
    }

    private static ResourceLocation idOf(ItemStack stack) {
        return BuiltInRegistries.ITEM.getKey(stack.getItem());
    }
}
