package com.leclowndu93150.thaumaturge.api.golems;

import java.util.Objects;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.event.entity.EntityEvent;

/**
 * Fired on the NeoForge game event bus when a golem's default name is read. It runs on both logical
 * sides, so a listener should answer the same on both. A custom name, such as one from a name tag,
 * still replaces the default name.
 *
 * @since 1.2.2
 */
public final class GolemNameEvent extends EntityEvent {
    private final IGolemAPI golem;
    private Component name;

    /**
     * Constructs the event. Fired by the implementation; addons receive it, they do not build it.
     *
     * @param golem the golem being named
     * @param name  the name made from the golem's material
     */
    public GolemNameEvent(IGolemAPI golem, Component name) {
        super(golem.asEntity());
        this.golem = golem;
        this.name = name;
    }

    /**
     * The golem being named.
     *
     * @return the golem
     */
    public IGolemAPI getGolem() {
        return golem;
    }

    /**
     * The golem's default name.
     *
     * @return the name, reflecting any earlier listener's changes
     */
    public Component getName() {
        return name;
    }

    /**
     * Sets the golem's default name.
     *
     * @param name the new name
     */
    public void setName(Component name) {
        this.name = Objects.requireNonNull(name, "name");
    }
}
