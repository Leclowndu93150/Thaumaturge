package com.leclowndu93150.thaumaturge.content.aspect;

import com.leclowndu93150.thaumaturge.Thaumaturge;
import com.leclowndu93150.thaumaturge.api.aspect.AspectList;
import com.leclowndu93150.thaumaturge.api.aspect.IAspectIndex;
import com.leclowndu93150.thaumaturge.api.aspect.IAspectRecipeContributor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;

abstract class AbstractIngredientAspectContributor implements IAspectRecipeContributor {
    private final String recipeKind;
    private Map<Item, List<Candidate>> candidates = Map.of();

    protected record Candidate(List<Ingredient> ingredients, ItemStack output) {
    }

    protected AbstractIngredientAspectContributor(String recipeKind) {
        this.recipeKind = recipeKind;
    }

    protected abstract Optional<Candidate> candidateOf(Recipe<?> recipe);

    @Override
    public final void beginBuild(RecipeManager recipes, HolderLookup.Provider registries) {
        Map<Item, List<Candidate>> map = new HashMap<>();
        int skipped = 0;
        for (RecipeHolder<?> holder : AspectRecipes.usable(recipes)) {
            try {
                candidateOf(holder.value()).filter(AbstractIngredientAspectContributor::makesSomethingNew)
                        .ifPresent(candidate -> map.computeIfAbsent(candidate.output().getItem(), item -> new ArrayList<>()).add(candidate));
            } catch (RuntimeException e) {
                skipped++;
            }
        }
        if (skipped > 0) {
            Thaumaturge.LOGGER.warn("Skipped {} {} recipes with unreadable results while indexing aspects", skipped, recipeKind);
        }
        candidates = map;
    }

    private static boolean makesSomethingNew(Candidate candidate) {
        ItemStack output = candidate.output();
        return !output.isEmpty() && !RecipeAspectDerivation.consumesItself(output.getItem(), candidate.ingredients());
    }

    @Override
    public final Optional<AspectList> derive(Item item, RecipeManager recipes, HolderLookup.Provider registries, IAspectIndex partial) {
        List<Candidate> list = candidates.get(item);
        if (list == null) {
            return Optional.empty();
        }
        AspectList best = null;
        int bestSize = Integer.MAX_VALUE;
        for (Candidate candidate : list) {
            AspectList out = RecipeAspectDerivation.fromIngredients(candidate.ingredients(), candidate.output().getCount(), partial);
            int size = out.totalAmount();
            if (size > 0 && size < bestSize) {
                best = out;
                bestSize = size;
            }
        }
        return Optional.ofNullable(best);
    }
}
