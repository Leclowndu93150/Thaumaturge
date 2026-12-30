package com.leclowndu93150.thaumaturge.content.spell.delivery;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.EntityHitResult;

public final class SelfHitResult extends EntityHitResult {
    public SelfHitResult(LivingEntity caster) {
        super(caster, caster.getBoundingBox().getCenter());
    }
}
