package com.leclowndu93150.thaumaturge.api.casters;

import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;

/**
 * An item that carries foci for a caster. Pouches in the player's inventory, or worn in a Curios slot
 * that accepts them, feed the radial focus menu and receive the focus a caster swaps out.
 *
 * <p>Implemented by the Focus Pouch. Each implementation chooses its own number of slots and where
 * it keeps its contents on the stack. Store them in a network-synchronized data component so the
 * client sees the same foci as the server.
 *
 * @since 1.2.0
 */
public interface IFocusPouch {
    /**
     * Returns the number of focus slots this pouch has.
     *
     * @param pouch the pouch stack
     * @return the slot count, never negative
     */
    int getFocusSlots(ItemStack pouch);

    /**
     * Returns a copy of the pouch contents, one entry per slot.
     *
     * @param pouch the pouch stack
     * @return a list sized to {@link #getFocusSlots(ItemStack)}, with {@link ItemStack#EMPTY} for
     *         empty slots
     */
    NonNullList<ItemStack> getFoci(ItemStack pouch);

    /**
     * Replaces the pouch contents.
     *
     * @param pouch the pouch stack to modify in place
     * @param foci  the new contents, one entry per slot
     */
    void setFoci(ItemStack pouch, NonNullList<ItemStack> foci);
}
