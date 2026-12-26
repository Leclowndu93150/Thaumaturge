package com.leclowndu93150.thaumaturge.client.extensions;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.DyedItemColor;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;

final class RobeArmorClientExtension implements IClientItemExtensions {
    static final int DEFAULT_DYE_COLOR = 0xFF6A3880;

    @Override
    public int getDefaultDyeColor(ItemStack stack) {
        return DyedItemColor.getOrDefault(stack, DEFAULT_DYE_COLOR);
    }
}
