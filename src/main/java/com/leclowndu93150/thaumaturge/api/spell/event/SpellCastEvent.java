package com.leclowndu93150.thaumaturge.api.spell.event;

import com.leclowndu93150.thaumaturge.api.spell.CastStyle;
import com.leclowndu93150.thaumaturge.api.spell.Spell;
import com.leclowndu93150.thaumaturge.api.spell.cast.SpellState;
import java.util.Objects;
import java.util.UUID;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.ICancellableEvent;

/**
 * Fired on the game bus around a cast started by a caster item or a mob. Server side only.
 *
 * @since 1.0.0
 */
public abstract sealed class SpellCastEvent extends Event
        permits SpellCastEvent.Pre, SpellCastEvent.Start, SpellCastEvent.Post {
    private final LivingEntity caster;
    private final ItemStack focus;
    private final Spell spell;

    /**
     * Creates the event.
     *
     * @param caster the casting entity
     * @param focus  the focus the spell comes from, empty for mob casts
     * @param spell  the spell
     */
    protected SpellCastEvent(LivingEntity caster, ItemStack focus, Spell spell) {
        this.caster = caster;
        this.focus = focus;
        this.spell = spell;
    }

    /**
     * The casting entity.
     *
     * @return the caster
     */
    public LivingEntity caster() {
        return caster;
    }

    /**
     * The focus the spell comes from.
     *
     * @return the focus stack, empty for mob casts
     */
    public ItemStack focus() {
        return focus;
    }

    /**
     * The spell being cast.
     *
     * @return the spell
     */
    public Spell spell() {
        return spell;
    }

    /**
     * The cast style.
     *
     * @return the spell's style
     */
    public CastStyle style() {
        return spell.style();
    }

    /**
     * Fired before vis is paid. Cancelling stops the cast without paying or starting a cooldown.
     *
     * @since 1.0.0
     */
    public static final class Pre extends SpellCastEvent implements ICancellableEvent {
        private float power;
        private float visCost;

        /**
         * Creates the event.
         *
         * @param caster  the casting entity
         * @param focus   the focus, empty for mob casts
         * @param spell   the spell
         * @param power   the starting power multiplier (charge, channel pulse)
         * @param visCost the vis this cast will drain, 0 for mob casts
         */
        public Pre(LivingEntity caster, ItemStack focus, Spell spell, float power, float visCost) {
            super(caster, focus, spell);
            this.power = power;
            this.visCost = visCost;
        }

        /**
         * The power multiplier the spell starts with.
         *
         * @return the multiplier
         */
        public float power() {
            return power;
        }

        /**
         * Replaces the starting power multiplier.
         *
         * @param power the multiplier, clamped to zero or more
         */
        public void setPower(float power) {
            this.power = Math.max(0.0F, power);
        }

        /**
         * The vis the cast will drain before discounts.
         *
         * @return the vis cost
         */
        public float visCost() {
            return visCost;
        }

        /**
         * Replaces the vis cost.
         *
         * @param visCost the vis, clamped to zero or more
         */
        public void setVisCost(float visCost) {
            this.visCost = Math.max(0.0F, visCost);
        }
    }

    /**
     * Fired once a cast goes ahead, before the root node runs. The vis for a wand cast has been paid
     * by then. Players in creative mode, mobs and casts made through the API pay no vis, so this event
     * does not mean that vis was spent. Carries the id the cast shares with all its delayed parts, and
     * the state the root node starts with.
     *
     * @since 1.2.0
     */
    public static final class Start extends SpellCastEvent {
        private final UUID castId;
        private SpellState state;

        /**
         * Creates the event.
         *
         * @param caster the casting entity
         * @param focus  the focus, empty for mob casts
         * @param spell  the spell
         * @param castId the id of this cast
         * @param state  the state the root node starts with
         */
        public Start(LivingEntity caster, ItemStack focus, Spell spell, UUID castId, SpellState state) {
            super(caster, focus, spell);
            this.castId = castId;
            this.state = state;
        }

        /**
         * The id of this cast, the same one {@link com.leclowndu93150.thaumaturge.api.spell.cast.CastContext#castId()}
         * returns for every node it runs, including delayed ones.
         *
         * @return the cast id
         */
        public UUID castId() {
            return castId;
        }

        /**
         * The state the root node starts with.
         *
         * @return the state
         */
        public SpellState state() {
            return state;
        }

        /**
         * Replaces the state the root node starts with.
         *
         * @param state the new state
         */
        public void setState(SpellState state) {
            this.state = Objects.requireNonNull(state, "state");
        }
    }

    /**
     * Fired after the spell ran its instant part. Carriers launched by the spell may still be in
     * flight.
     *
     * @since 1.0.0
     */
    public static final class Post extends SpellCastEvent {
        /**
         * Creates the event.
         *
         * @param caster the casting entity
         * @param focus  the focus, empty for mob casts
         * @param spell  the spell
         */
        public Post(LivingEntity caster, ItemStack focus, Spell spell) {
            super(caster, focus, spell);
        }
    }
}
