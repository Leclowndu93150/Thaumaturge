package com.leclowndu93150.thaumaturge.api.wands;

import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.Event;
import org.jspecify.annotations.Nullable;

/**
 * Fired on the NeoForge game event bus when a wand works out what one aspect of vis costs, to let
 * listeners add a discount for that aspect. It covers spells, wand crafting, the cost line in the
 * wand's tooltip and the costs on the wand dial.
 *
 * <p>The discount works like the one from worn gear: 0.1 takes ten percentage points off the cost
 * modifier. The lowest modifier a wand can reach still applies. The event fires on both sides and
 * often, so listeners must be cheap and must give the same answer on both sides.
 *
 * @since 1.2.0
 */
public final class WandAspectDiscountEvent extends Event {
    private final ItemStack wand;
    private final @Nullable Player player;
    private final ResourceKey<IAspect> aspect;
    private final boolean crafting;
    private float discount;

    /**
     * Constructs the event. Fired by the implementation; addons receive it, they do not build it.
     *
     * @param wand     the wand that pays
     * @param player   the player using the wand, or null when there is none
     * @param aspect   the primal aspect being priced
     * @param crafting whether the vis is spent on crafting
     */
    public WandAspectDiscountEvent(
            ItemStack wand, @Nullable Player player, ResourceKey<IAspect> aspect, boolean crafting) {
        this.wand = wand;
        this.player = player;
        this.aspect = aspect;
        this.crafting = crafting;
    }

    /**
     * The wand that pays. Listeners must not modify it.
     *
     * @return the wand stack
     */
    public ItemStack getWand() {
        return wand;
    }

    /**
     * The player using the wand.
     *
     * @return the player, or null when there is none, as in the wand's tooltip
     */
    public @Nullable Player getPlayer() {
        return player;
    }

    /**
     * The primal aspect being priced.
     *
     * @return the aspect
     */
    public ResourceKey<IAspect> getAspect() {
        return aspect;
    }

    /**
     * Whether the vis is spent on crafting instead of a spell.
     *
     * @return true for crafting
     */
    public boolean isCrafting() {
        return crafting;
    }

    /**
     * The discount added by listeners so far.
     *
     * @return the discount, 0 when there is none
     */
    public float getDiscount() {
        return discount;
    }

    /**
     * Adds to the discount.
     *
     * @param amount the discount to add, negative to make the aspect cost more
     * @throws IllegalArgumentException when the amount is not a finite number
     */
    public void addDiscount(float amount) {
        if (!Float.isFinite(amount)) {
            throw new IllegalArgumentException("Discount must be finite, was " + amount);
        }
        discount += amount;
    }
}
