package com.leclowndu93150.thaumaturge.client.network;

import com.leclowndu93150.thaumaturge.network.effect.ClientboundParticleBatchPayload;
import com.leclowndu93150.thaumaturge.network.effect.ClientboundSpawnParticlePayload;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public final class SpawnParticleClientHandler {
    private SpawnParticleClientHandler() {}

    public static void handle(ClientboundSpawnParticlePayload payload, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            ClientLevel level = Minecraft.getInstance().level;
            if (level != null) {
                spawn(level, payload);
            }
        });
    }

    public static void handleBatch(ClientboundParticleBatchPayload payload, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            ClientLevel level = Minecraft.getInstance().level;
            if (level != null) {
                payload.particles().forEach(particle -> spawn(level, particle));
            }
        });
    }

    private static void spawn(ClientLevel level, ClientboundSpawnParticlePayload particle) {
        level.addParticle(particle.options(), particle.x(), particle.y(), particle.z(), particle.vx(), particle.vy(), particle.vz());
    }
}
