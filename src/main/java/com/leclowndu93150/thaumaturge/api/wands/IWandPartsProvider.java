package com.leclowndu93150.thaumaturge.api.wands;

import net.minecraft.world.item.ItemStack;

/**
 * An item that supplies its own wand cap and rod instead of reading them from the
 * {@code thaumaturge:wand_parts} data component. Suited to casting items whose parts are fixed by
 * the item itself.
 *
 * <p>Vis capacity, cost modifiers, charging and rendering check this interface before the data
 * component. Wand assembly and JEI subtypes only read the data component. The methods run on either
 * logical side and should return the same parts on both.
 *
 * @since 1.2.2
 */
public interface IWandPartsProvider {
    /**
     * Returns the cap of the given stack.
     *
     * @param stack the stack being queried
     * @return the cap, never null
     */
    WandCap getWandCap(ItemStack stack);

    /**
     * Returns the rod of the given stack.
     *
     * @param stack the stack being queried
     * @return the rod, never null
     */
    WandRod getWandRod(ItemStack stack);

    /**
     * Whether the stack counts as a sceptre, which raises its capacity and craft cost.
     *
     * @param stack the stack being queried
     * @return true for a sceptre; false by default
     */
    default boolean isWandSceptre(ItemStack stack) {
        return false;
    }
}
