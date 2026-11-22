package com.leclowndu93150.thaumaturge.content.effect;

import net.minecraft.core.particles.ParticleOptions;

interface ParticleSink {
    void add(ParticleOptions particle, double px, double py, double pz, double mx, double my, double mz);
}
