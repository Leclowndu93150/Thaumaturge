package com.leclowndu93150.thaumaturge.content.effect;

import com.leclowndu93150.thaumaturge.network.effect.ClientboundParticleBatchPayload;
import com.leclowndu93150.thaumaturge.network.effect.ClientboundSpawnParticlePayload;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

public final class ParticleBatch implements ParticleSink {
    private final List<ClientboundSpawnParticlePayload> pending = new ArrayList<>();

    @Override
    public void add(ParticleOptions particle, double px, double py, double pz, double mx, double my, double mz) {
        pending.add(new ClientboundSpawnParticlePayload(particle, px, py, pz, mx, my, mz));
    }

    public void send(ServerLevel level, Vec3 origin) {
        for (int from = 0; from < pending.size(); from += ClientboundParticleBatchPayload.MAX_PARTICLES) {
            int to = Math.min(pending.size(), from + ClientboundParticleBatchPayload.MAX_PARTICLES);
            ClientboundParticleBatchPayload payload = new ClientboundParticleBatchPayload(List.copyOf(pending.subList(from, to)));
            PacketDistributor.sendToPlayersNear(level, null, origin.x, origin.y, origin.z, Effects.DEFAULT_RADIUS, payload);
        }
        pending.clear();
    }
}
