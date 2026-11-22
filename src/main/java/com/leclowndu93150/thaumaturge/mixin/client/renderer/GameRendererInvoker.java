package com.leclowndu93150.thaumaturge.mixin.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(GameRenderer.class)
public interface GameRendererInvoker {
    @Invoker("setPostEffect")
    void thaumaturge$setPostEffect(Identifier id);

    @Invoker("bobHurt")
    void thaumaturge$bobHurt(CameraRenderState cameraState, PoseStack poseStack);

    @Invoker("bobView")
    void thaumaturge$bobView(CameraRenderState cameraState, PoseStack poseStack);
}
