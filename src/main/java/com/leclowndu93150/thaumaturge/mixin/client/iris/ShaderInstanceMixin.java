package com.leclowndu93150.thaumaturge.mixin.client.iris;

import com.leclowndu93150.thaumaturge.client.render.TTShaders;
import net.irisshaders.iris.shadows.ShadowRenderer;
import net.minecraft.client.renderer.ShaderInstance;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ShaderInstance.class, priority = 900)
public abstract class ShaderInstanceMixin {
    @Dynamic("Added to ShaderInstance by Iris's MixinShaderInstance")
    @Inject(method = "iris$shouldSkipThis", at = @At("HEAD"), cancellable = true, require = 0, remap = false)
    private void thaumaturge$allowCustomEffectShaders(CallbackInfoReturnable<Boolean> cir) {
        ShaderInstance shader = (ShaderInstance) (Object) this;
        if (!ShadowRenderer.ACTIVE && TTShaders.isIrisAllowedCustomEffectShader(shader)) {
            cir.setReturnValue(false);
        }
    }
}
