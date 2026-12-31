package com.leclowndu93150.thaumaturge.api.entity;

import java.util.Objects;
import net.minecraft.world.entity.Mob;
import net.neoforged.neoforge.event.entity.EntityEvent;

/**
 * Fired on the NeoForge game event bus when a crimson portal is about to send a mob. It runs on the
 * logical server only, for lesser and greater portals, and also for the leader a greater portal sends.
 * The mob is not in the world yet.
 *
 * @since 1.2.0
 */
public final class CultistPortalSummonEvent extends EntityEvent {
    private final Mob portal;
    private Mob arrival;

    /**
     * Constructs the event. Fired by the implementation; addons receive it, they do not build it.
     *
     * @param portal  the portal
     * @param arrival the mob the portal picked
     */
    public CultistPortalSummonEvent(Mob portal, Mob arrival) {
        super(portal);
        this.portal = portal;
        this.arrival = arrival;
    }

    /**
     * The portal sending the mob.
     *
     * @return the portal
     */
    public Mob getPortal() {
        return portal;
    }

    /**
     * The mob about to arrive.
     *
     * @return the mob, reflecting any earlier listener's changes
     */
    public Mob getArrival() {
        return arrival;
    }

    /**
     * Sends another mob instead. The portal places it, finalizes its spawn and adds it to the world, so
     * pass a new mob that has not been added yet.
     *
     * @param arrival the mob to send
     */
    public void setArrival(Mob arrival) {
        this.arrival = Objects.requireNonNull(arrival, "arrival");
    }
}
