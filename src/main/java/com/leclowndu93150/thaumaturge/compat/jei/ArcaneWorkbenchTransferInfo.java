package com.leclowndu93150.thaumaturge.compat.jei;

import com.leclowndu93150.thaumaturge.api.aspect.AspectInstance;
import com.leclowndu93150.thaumaturge.api.aspect.AspectList;
import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import com.leclowndu93150.thaumaturge.compat.jei.category.ArcaneWorkbenchCategory;
import com.leclowndu93150.thaumaturge.content.recipe.workbench.ArcaneCraftingRecipe;
import com.leclowndu93150.thaumaturge.content.workbench.MenuArcaneWorkbench;
import com.leclowndu93150.thaumaturge.content.workbench.SlotCrystalEssentia;
import com.leclowndu93150.thaumaturge.registry.TTMenus;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;
import mezz.jei.api.recipe.transfer.IRecipeTransferInfo;
import mezz.jei.api.recipe.types.IRecipeType;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;

final class ArcaneWorkbenchTransferInfo implements IRecipeTransferInfo<MenuArcaneWorkbench, RecipeHolder<ArcaneCraftingRecipe>> {
    @Override
    public Class<? extends MenuArcaneWorkbench> getContainerClass() {
        return MenuArcaneWorkbench.class;
    }

    @Override
    public Optional<MenuType<MenuArcaneWorkbench>> getMenuType() {
        return Optional.of(TTMenus.ARCANE_WORKBENCH.get());
    }

    @Override
    public IRecipeType<RecipeHolder<ArcaneCraftingRecipe>> getRecipeType() {
        return ArcaneWorkbenchCategory.RECIPE_TYPE;
    }

    @Override
    public boolean canHandle(MenuArcaneWorkbench menu, RecipeHolder<ArcaneCraftingRecipe> recipe) {
        return true;
    }

    @Override
    public List<Slot> getRecipeSlots(MenuArcaneWorkbench menu, RecipeHolder<ArcaneCraftingRecipe> recipe) {
        List<Slot> slots = new ArrayList<>(menu.gridSlots());
        unfilledCrystals(menu, recipe.value()).forEach(primal -> slots.add(menu.crystalSlot(primal)));
        return slots;
    }

    @Override
    public List<Slot> getInventorySlots(MenuArcaneWorkbench menu, RecipeHolder<ArcaneCraftingRecipe> recipe) {
        return menu.playerSlots();
    }

    static IntStream unfilledCrystals(MenuArcaneWorkbench menu, ArcaneCraftingRecipe recipe) {
        AspectList cost = recipe.crystalCost();
        return IntStream.range(0, MenuArcaneWorkbench.PRIMAL_ORDER.size()).filter(primal -> isUnfilled(menu.crystalSlot(primal), MenuArcaneWorkbench.PRIMAL_ORDER.get(primal), cost));
    }

    private static boolean isUnfilled(Slot slot, ResourceKey<IAspect> aspect, AspectList cost) {
        int needed = cost.entries().stream().filter(entry -> entry.aspect().is(aspect)).mapToInt(AspectInstance::amount).sum();
        ItemStack held = slot.getItem();
        boolean filled = SlotCrystalEssentia.isValidCrystal(held, aspect) && held.getCount() >= needed;
        return needed > 0 && !filled;
    }
}
