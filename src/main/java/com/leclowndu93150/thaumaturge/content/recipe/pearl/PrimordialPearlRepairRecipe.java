package com.leclowndu93150.thaumaturge.content.recipe.pearl;

import com.leclowndu93150.thaumaturge.content.item.PrimordialPearlItem;
import com.leclowndu93150.thaumaturge.registry.TTItems;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.NonNullList;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

public final class PrimordialPearlRepairRecipe extends CustomRecipe {
    public static final PrimordialPearlRepairRecipe INSTANCE = new PrimordialPearlRepairRecipe();
    public static final RecipeSerializer<PrimordialPearlRepairRecipe> SERIALIZER = new RecipeSerializer<>(MapCodec.unit(INSTANCE), StreamCodec.unit(INSTANCE));

    private static final int PEARLS_COMBINED = 2;
    private static final int NO_MATCH = -1;

    @Override
    public boolean matches(CraftingInput input, Level level) {
        return remainingDurability(input) != NO_MATCH;
    }

    @Override
    public ItemStack assemble(CraftingInput input) {
        int remaining = remainingDurability(input);
        if (remaining == NO_MATCH) {
            return ItemStack.EMPTY;
        }
        ItemStack result = new ItemStack(TTItems.PRIMORDIAL_PEARL.get());
        result.setDamageValue(Math.max(0, PrimordialPearlItem.MAX_DAMAGE - remaining));
        return result;
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(CraftingInput input) {
        return NonNullList.withSize(input.size(), ItemStack.EMPTY);
    }

    @Override
    public RecipeSerializer<? extends CustomRecipe> getSerializer() {
        return SERIALIZER;
    }

    private static int remainingDurability(CraftingInput input) {
        int pearls = 0;
        int durability = 0;
        for (ItemStack stack : input.items()) {
            if (stack.isEmpty()) {
                continue;
            }
            if (!isUsablePearl(stack) || ++pearls > PEARLS_COMBINED) {
                return NO_MATCH;
            }
            durability += PrimordialPearlItem.MAX_DAMAGE - stack.getDamageValue();
        }
        return pearls == PEARLS_COMBINED ? durability : NO_MATCH;
    }

    private static boolean isUsablePearl(ItemStack stack) {
        return stack.is(TTItems.PRIMORDIAL_PEARL) && stack.getCount() == 1 && stack.getDamageValue() < PrimordialPearlItem.MAX_DAMAGE;
    }
}
