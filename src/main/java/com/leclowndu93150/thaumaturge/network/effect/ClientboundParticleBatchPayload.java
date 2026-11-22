package com.leclowndu93150.thaumaturge.network.effect;

import com.leclowndu93150.thaumaturge.TTIds;
import java.util.List;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record ClientboundParticleBatchPayload(List<ClientboundSpawnParticlePayload> particles) implements CustomPacketPayload {
    public static final int MAX_PARTICLES = 256;
    public static final Type<ClientboundParticleBatchPayload> TYPE = new Type<>(TTIds.rl("spawn_particle_batch"));

    public static final StreamCodec<RegistryFriendlyByteBuf, ClientboundParticleBatchPayload> STREAM_CODEC = ClientboundSpawnParticlePayload.STREAM_CODEC.apply(ByteBufCodecs.list(MAX_PARTICLES))
            .map(ClientboundParticleBatchPayload::new, ClientboundParticleBatchPayload::particles);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
