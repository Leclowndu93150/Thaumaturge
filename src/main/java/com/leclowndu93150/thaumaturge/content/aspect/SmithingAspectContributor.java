package com.leclowndu93150.thaumaturge.content.aspect;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.SmithingRecipeInput;
import net.minecraft.world.item.crafting.SmithingTransformRecipe;

public final class SmithingAspectContributor extends AbstractIngredientAspectContributor {
    private static final SmithingRecipeInput EMPTY_INPUT = new SmithingRecipeInput(ItemStack.EMPTY, ItemStack.EMPTY, ItemStack.EMPTY);

    public SmithingAspectContributor() {
        super("smithing");
    }

    @Override
    protected Optional<Candidate> candidateOf(Recipe<?> recipe) {
        if (recipe instanceof SmithingTransformRecipe smithing) {
            List<Ingredient> parts = Stream.of(smithing.templateIngredient(), Optional.of(smithing.baseIngredient()), smithing.additionIngredient()).flatMap(Optional::stream).toList();
            return Optional.of(new Candidate(parts, smithing.assemble(EMPTY_INPUT)));
        }
        return Optional.empty();
    }
}
