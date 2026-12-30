package com.leclowndu93150.thaumaturge.mixin.world.entity.ai.sensing;

import com.leclowndu93150.thaumaturge.content.equipment.PiglinMask;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.sensing.HoglinSpecificSensor;
import net.minecraft.world.entity.monster.hoglin.Hoglin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(HoglinSpecificSensor.class)
public abstract class HoglinSpecificSensorMixin {
    @ModifyReturnValue(method = "findNearestRepellent", at = @At("RETURN"))
    private Optional<BlockPos> thaumaturge$fearPiglinMask(Optional<BlockPos> original, ServerLevel level, Hoglin body) {
        return PiglinMask.hoglinRepellent(level, body, original);
    }
}
