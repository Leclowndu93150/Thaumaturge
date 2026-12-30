package com.leclowndu93150.thaumaturge.mixin.world.entity.monster.piglin;

import com.leclowndu93150.thaumaturge.content.equipment.PiglinMask;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import java.util.Optional;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.piglin.AbstractPiglin;
import net.minecraft.world.entity.monster.piglin.PiglinBruteAi;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PiglinBruteAi.class)
public abstract class PiglinBruteAiMixin {
    @ModifyReturnValue(method = "findNearestValidAttackTarget", at = @At("RETURN"))
    private static Optional<? extends LivingEntity> thaumaturge$trustPiglinMask(Optional<? extends LivingEntity> original, ServerLevel level, AbstractPiglin body) {
        return PiglinMask.bruteTarget(body, original);
    }
}
