package com.leclowndu93150.thaumaturge.compat.jei;

import com.leclowndu93150.thaumaturge.content.recipe.workbench.ArcaneCraftingRecipe;
import com.leclowndu93150.thaumaturge.content.workbench.InventoryArcaneWorkbench;
import com.leclowndu93150.thaumaturge.content.workbench.MenuArcaneWorkbench;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import mezz.jei.api.gui.ingredient.IRecipeSlotView;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandlerHelper;
import mezz.jei.api.recipe.types.IRecipeType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.jspecify.annotations.Nullable;

public final class ArcaneWorkbenchTransferHandler implements IRecipeTransferHandler<MenuArcaneWorkbench, RecipeHolder<ArcaneCraftingRecipe>> {
    private static final int GRID_VIEWS = InventoryArcaneWorkbench.CRAFTING_SLOTS;

    private final IRecipeTransferHandlerHelper helper;
    private final IRecipeTransferHandler<MenuArcaneWorkbench, RecipeHolder<ArcaneCraftingRecipe>> basic;

    public ArcaneWorkbenchTransferHandler(IRecipeTransferHandlerHelper helper) {
        this.helper = helper;
        this.basic = helper.createUnregisteredRecipeTransferHandler(new ArcaneWorkbenchTransferInfo());
    }

    @Override
    public Class<? extends MenuArcaneWorkbench> getContainerClass() {
        return basic.getContainerClass();
    }

    @Override
    public Optional<MenuType<MenuArcaneWorkbench>> getMenuType() {
        return basic.getMenuType();
    }

    @Override
    public IRecipeType<RecipeHolder<ArcaneCraftingRecipe>> getRecipeType() {
        return basic.getRecipeType();
    }

    @Override
    public @Nullable IRecipeTransferError transferRecipe(MenuArcaneWorkbench menu, RecipeHolder<ArcaneCraftingRecipe> recipe, IRecipeSlotsView recipeSlots, Player player, boolean maxTransfer, boolean doTransfer) {
        List<IRecipeSlotView> inputs = recipeSlots.getSlotViews(RecipeIngredientRole.INPUT);
        List<IRecipeSlotView> wanted = new ArrayList<>(inputs.subList(0, GRID_VIEWS));
        ArcaneWorkbenchTransferInfo.unfilledCrystals(menu, recipe.value()).forEach(primal -> wanted.add(inputs.get(GRID_VIEWS + primal)));
        return basic.transferRecipe(menu, recipe, helper.createRecipeSlotsView(wanted), player, maxTransfer, doTransfer);
    }
}
