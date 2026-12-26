package com.leclowndu93150.thaumaturge.content.spell.engine;

import com.leclowndu93150.thaumaturge.api.spell.SpellRegistries;
import com.leclowndu93150.thaumaturge.api.spell.fx.SpellFx;
import com.leclowndu93150.thaumaturge.api.spell.fx.SpellFxStyle;
import com.leclowndu93150.thaumaturge.content.effect.Effects;
import com.leclowndu93150.thaumaturge.network.effect.ClientboundSpellFxPayload;
import com.leclowndu93150.thaumaturge.registry.TTSpellFx;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jspecify.annotations.Nullable;

final class SpellFxBatch implements SpellFx {
    private static final int MAX_EVENTS = 24;
    private static final int MAX_ARCS = 8;
    private static final int NO_CASTER = -1;
    private static final double BROADCAST_RADIUS = 64.0;

    private final ServerLevel level;
    private final List<ClientboundSpellFxPayload.Event> events = new ArrayList<>();
    private @Nullable WandOrigin wand;
    private Vec3 anchor;
    private int arcs;

    SpellFxBatch(ServerLevel level) {
        this.level = level;
    }

    void startAt(@Nullable WandOrigin wand) {
        this.wand = wand;
    }

    @Override
    public void impact(Identifier style, Vec3 at, int color) {
        add(style, at, Vec3.ZERO, color, false);
    }

    @Override
    public void burst(Identifier style, Vec3 at, Vec3 direction, int color) {
        add(style, at, direction, color, true);
    }

    @Override
    public void arc(Vec3 from, Vec3 to, int color, float width) {
        if (arcs++ < MAX_ARCS) {
            WandOrigin origin = wandAt(from);
            Vec3 start = origin == null ? from : origin.tip();
            Effects.boltStrike(level, start).sourceEntity(origin == null ? null : origin.caster()).to(to).color(color).width(width).send();
        }
    }

    @Override
    public void beam(Vec3 from, Vec3 to, int color, int ticks, boolean struck) {
        if (arcs++ < MAX_ARCS) {
            WandOrigin origin = wandAt(from);
            Vec3 start = origin == null ? from : origin.tip();
            Effects.drillBeam(level, start).heldBy(origin == null ? null : origin.caster()).to(to).color(color).age(ticks).struck(struck).send();
        }
    }

    void flush() {
        if (events.isEmpty()) {
            return;
        }
        ClientboundSpellFxPayload payload = new ClientboundSpellFxPayload(anchor, wand == null ? NO_CASTER : wand.caster().getId(), List.copyOf(events));
        PacketDistributor.sendToPlayersNear(level, null, anchor.x, anchor.y, anchor.z, BROADCAST_RADIUS, payload);
        events.clear();
        anchor = null;
    }

    private void add(Identifier style, Vec3 at, Vec3 motion, int color, boolean directed) {
        if (events.size() >= MAX_EVENTS) {
            return;
        }
        WandOrigin origin = directed ? wandAt(at) : null;
        Vec3 spot = origin == null ? at : origin.tip();
        if (anchor == null) {
            anchor = spot;
        }
        Vec3 offset = spot.subtract(anchor);
        events.add(new ClientboundSpellFxPayload.Event(resolve(style), (float) offset.x, (float) offset.y, (float) offset.z, (float) motion.x, (float) motion.y, (float) motion.z, color, directed,
                origin != null));
    }

    private @Nullable WandOrigin wandAt(Vec3 position) {
        return wand != null && wand.position().equals(position) ? wand : null;
    }

    private static Holder<SpellFxStyle> resolve(Identifier style) {
        Optional<Holder.Reference<SpellFxStyle>> holder = SpellRegistries.fxStyles().get(style);
        return holder.isPresent() ? holder.get() : TTSpellFx.SPARKLE;
    }
}
