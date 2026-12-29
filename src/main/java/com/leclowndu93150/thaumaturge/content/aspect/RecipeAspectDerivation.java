package com.leclowndu93150.thaumaturge.content.aspect;

import com.leclowndu93150.thaumaturge.api.aspect.AspectInstance;
import com.leclowndu93150.thaumaturge.api.aspect.AspectList;
import com.leclowndu93150.thaumaturge.api.aspect.IAspectIndex;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

final class RecipeAspectDerivation {
    private static final float INGREDIENT_SHARE = 0.75F;
    private static final float ROUNDED_UP_FROM = 0.75F;
    private static final float ROUNDED_UP_BELOW = 1.0F;
    private static final int MIN_OUTPUT_COUNT = 1;

    private static final Comparator<Identifier> VANILLA_FIRST = Comparator.comparing((Identifier id) -> !id.getNamespace().equals(Identifier.DEFAULT_NAMESPACE))
            .thenComparing(Comparator.naturalOrder());

    private RecipeAspectDerivation() {}

    static AspectList fromIngredients(List<Ingredient> ingredients, int outputCount, IAspectIndex partial) {
        AspectList totals = AspectList.EMPTY;
        for (Ingredient ingredient : ingredients) {
            ItemStack representative = cheapest(ingredient, partial);
            if (!representative.isEmpty()) {
                totals = totals.add(partial.of(representative));
            }
        }
        return scale(totals, outputCount);
    }

    static AspectList scale(AspectList totals, int outputCount) {
        int count = Math.max(MIN_OUTPUT_COUNT, outputCount);
        AspectList result = AspectList.EMPTY;
        for (AspectInstance entry : totals.entries()) {
            float value = entry.amount() * INGREDIENT_SHARE / count;
            int amount = value >= ROUNDED_UP_FROM && value < ROUNDED_UP_BELOW ? 1 : (int) value;
            if (amount > 0) {
                result = result.add(entry.aspect(), amount);
            }
        }
        return result;
    }

    static AspectList drain(AspectList cost, int outputCount) {
        int count = Math.max(MIN_OUTPUT_COUNT, outputCount);
        AspectList result = AspectList.EMPTY;
        for (AspectInstance entry : cost.entries()) {
            int amount = (int) (Math.sqrt(entry.amount()) / count);
            if (amount > 0) {
                result = result.add(entry.aspect(), amount);
            }
        }
        return result;
    }

    static ItemStack representativeStack(Ingredient ingredient) {
        return alternatives(ingredient).findFirst().orElse(ItemStack.EMPTY);
    }

    static ItemStack cheapest(Ingredient ingredient, IAspectIndex partial) {
        return alternatives(ingredient).filter(stack -> !partial.of(stack).isEmpty()).min(Comparator.comparingInt(stack -> partial.of(stack).totalAmount()))
                .orElseGet(() -> representativeStack(ingredient));
    }

    static boolean consumesItself(Item item, List<Ingredient> ingredients) {
        return ingredients.stream().anyMatch(ingredient -> !ingredient.isEmpty() && ingredient.items().allMatch(holder -> holder.value() == item));
    }

    private static Stream<ItemStack> alternatives(Ingredient ingredient) {
        return ingredient.items().map(ItemStack::new).sorted(Comparator.comparing(RecipeAspectDerivation::idOf, VANILLA_FIRST));
    }

    private static Identifier idOf(ItemStack stack) {
        return BuiltInRegistries.ITEM.getKey(stack.getItem());
    }
}
