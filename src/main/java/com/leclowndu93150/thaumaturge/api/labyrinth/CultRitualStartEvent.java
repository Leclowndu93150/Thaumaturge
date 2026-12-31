package com.leclowndu93150.thaumaturge.api.labyrinth;

import net.neoforged.bus.api.Event;

/**
 * Fired on the NeoForge game event bus when a player comes near an obelisk site and the crimson cult
 * starts its ritual there. It runs on the logical server only, once per ritual, after the ritualists
 * have spawned.
 *
 * <p>Mobs a listener spawns with {@link SiteContext#spawnMember} belong to the site and count toward its
 * guards.
 *
 * @since 1.2.0
 */
public final class CultRitualStartEvent extends Event {
    private final SiteContext site;

    /**
     * Constructs the event. Fired by the implementation; addons receive it, they do not build it.
     *
     * @param site the site of the ritual
     */
    public CultRitualStartEvent(SiteContext site) {
        this.site = site;
    }

    /**
     * The site of the ritual.
     *
     * @return the site
     */
    public SiteContext getSite() {
        return site;
    }
}
