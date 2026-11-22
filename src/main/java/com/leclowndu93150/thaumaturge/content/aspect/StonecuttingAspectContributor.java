package com.leclowndu93150.thaumaturge.content.aspect;

import java.util.List;
import java.util.Optional;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.item.crafting.StonecutterRecipe;

public final class StonecuttingAspectContributor extends AbstractIngredientAspectContributor {
    private static final SingleRecipeInput EMPTY_INPUT = new SingleRecipeInput(ItemStack.EMPTY);

    public StonecuttingAspectContributor() {
        super("stonecutting");
    }

    @Override
    protected Optional<Candidate> candidateOf(Recipe<?> recipe) {
        if (recipe instanceof StonecutterRecipe cutting) {
            return Optional.of(new Candidate(List.of(cutting.input()), cutting.assemble(EMPTY_INPUT)));
        }
        return Optional.empty();
    }
}
