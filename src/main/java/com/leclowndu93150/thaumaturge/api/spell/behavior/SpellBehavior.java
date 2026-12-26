package com.leclowndu93150.thaumaturge.api.spell.behavior;

import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import com.leclowndu93150.thaumaturge.api.spell.cast.CastContext;
import com.leclowndu93150.thaumaturge.api.spell.cast.SpellTarget;
import com.leclowndu93150.thaumaturge.api.spell.part.SpellPartKind;
import java.util.List;
import java.util.Optional;
import java.util.function.ToIntFunction;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceKey;

/**
 * What a node does. Behaviours are configured once from JSON and shared by every spell using the
 * part, so they must keep no per-cast state; everything per cast comes through
 * {@link CastContext}.
 *
 * @see AbstractEffectBehavior
 * @see AbstractModifierBehavior
 * @since 1.0.0
 */
public interface SpellBehavior {
    /**
     * The type this behaviour was decoded with.
     *
     * @return the type
     */
    SpellBehaviorType<?> type();

    /**
     * Runs the node.
     *
     * @param ctx      the node's context
     * @param incoming the targets handed down by the parent
     */
    void execute(CastContext ctx, List<SpellTarget> incoming);

    /**
     * The most children a node of this behaviour may have.
     *
     * @return the maximum, 1 for chains, 0 for terminal nodes, more for branches
     */
    default int maxChildren() {
        return 1;
    }

    /**
     * The fewest children a finished node needs; fewer is reported as an empty branch.
     *
     * @return the minimum
     */
    default int minChildren() {
        return 0;
    }

    /**
     * Whether the node achieves something as the last node of a path. A path ending in a node that
     * does not is reported as leading nowhere.
     *
     * @return true when a leaf of this behaviour is useful
     */
    default boolean standalone() {
        return type().kind() == SpellPartKind.EFFECT;
    }

    /**
     * How many extra times the node re-runs its children, counted against the focus's repeat
     * limit.
     *
     * @param settings reads the node's resolved settings by key
     * @return the repeat count, 0 by default
     */
    default int repeats(ToIntFunction<String> settings) {
        return 0;
    }

    /**
     * Whether the node multiplies the targets it passes on by turning their directions, like a fan
     * or a scatter. A spell holds at most one kind of spreading part, and the part has to lead to a
     * delivery that is {@link #aimed()}.
     *
     * @return true for spreading parts, false by default
     * @since 1.2.0
     */
    default boolean spreads() {
        return false;
    }

    /**
     * Whether a delivery follows the direction of the targets handed to it. Only read for parts of
     * kind {@link SpellPartKind#DELIVERY}.
     *
     * @return false for deliveries that ignore direction, true by default
     * @since 1.2.0
     */
    default boolean aimed() {
        return true;
    }

    /**
     * Whether the part acts on blocks without collision, such as plants and torches. A ray that
     * leads to such a part stops at those blocks, every other ray passes through them.
     *
     * @param registries the registry lookup
     * @param aspect     the aspect the node works with, empty when it has none
     * @return true for parts that need to reach such blocks, false by default
     * @since 1.2.0
     */
    default boolean reachesSoftBlocks(HolderLookup.Provider registries, Optional<ResourceKey<IAspect>> aspect) {
        return false;
    }
}
