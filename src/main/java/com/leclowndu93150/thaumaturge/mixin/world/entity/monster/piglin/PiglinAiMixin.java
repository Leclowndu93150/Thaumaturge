package com.leclowndu93150.thaumaturge.mixin.world.entity.monster.piglin;

import com.leclowndu93150.thaumaturge.content.equipment.PiglinMask;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.monster.piglin.PiglinAi;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PiglinAi.class)
public abstract class PiglinAiMixin {
    @Inject(method = "angerNearbyPiglins", at = @At("TAIL"))
    private static void thaumaturge$angerBrutes(ServerLevel level, Player player, boolean onlyIfTheySeeThePlayer, CallbackInfo ci) {
        PiglinMask.angerBrutes(player, onlyIfTheySeeThePlayer);
    }
}
