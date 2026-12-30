package com.leclowndu93150.thaumaturge.api.warp;

import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.ICancellableEvent;

/**
 * Fired on the NeoForge game event bus when a warp check is about to pick an effect for a player. It
 * runs on the logical server only, and only when the check rolled a strength above zero.
 *
 * <p>Canceling the event skips the effect. The heartbeat, the lowered warp counter and the research
 * unlocked by reaching a warp level are not affected.
 *
 * @since 1.2.0
 */
public final class WarpOutcomeEvent extends Event implements ICancellableEvent {
    private final ServerPlayer player;
    private final int effectiveWarp;
    private final int normalWarp;
    private int strength;

    /**
     * Constructs the event. Fired by the implementation; addons receive it, they do not build it.
     *
     * @param player        the warped player
     * @param effectiveWarp the warp the check was rolled with
     * @param normalWarp    the player's normal warp
     * @param strength      the rolled strength
     */
    public WarpOutcomeEvent(ServerPlayer player, int effectiveWarp, int normalWarp, int strength) {
        this.player = player;
        this.effectiveWarp = effectiveWarp;
        this.normalWarp = normalWarp;
        this.strength = strength;
    }

    /**
     * The warped player.
     *
     * @return the player
     */
    public ServerPlayer getPlayer() {
        return player;
    }

    /**
     * The warp the check was rolled with, from all kinds of warp and worn gear, after its cap.
     *
     * @return the effective warp
     */
    public int getEffectiveWarp() {
        return effectiveWarp;
    }

    /**
     * The player's normal warp, without permanent warp, temporary warp and gear.
     *
     * @return the normal warp
     */
    public int getNormalWarp() {
        return normalWarp;
    }

    /**
     * The strength the effect is picked by. A higher strength usually reaches worse effects.
     *
     * @return the strength, reflecting any earlier listener's changes
     */
    public int getStrength() {
        return strength;
    }

    /**
     * Replaces the strength the effect is picked by.
     *
     * @param strength the new strength; zero or less picks no effect
     */
    public void setStrength(int strength) {
        this.strength = strength;
    }
}
