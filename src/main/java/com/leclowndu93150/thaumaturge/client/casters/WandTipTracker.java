package com.leclowndu93150.thaumaturge.client.casters;

import com.leclowndu93150.thaumaturge.mixin.client.renderer.GameRendererInvoker;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.state.GameRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.util.Util;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.jspecify.annotations.Nullable;

public final class WandTipTracker {
    private static final long STALE_MS = 250L;

    private static @Nullable Vec3 tip;
    private static long captureTime;

    private WandTipTracker() {}

    public static void capture(PoseStack poseStack, float tipModelY) {
        Minecraft minecraft = Minecraft.getInstance();
        GameRenderer renderer = minecraft.gameRenderer;
        GameRenderState frame = renderer.getGameRenderState();
        CameraRenderState camera = frame.levelRenderState.cameraRenderState;
        Vector3f point = poseStack.last().pose().transformPosition(new Vector3f(0.0F, tipModelY, 0.0F));
        camera.viewRotationMatrix.transformPosition(point);
        float spread = handSpread(camera);
        point.mul(spread, spread, 1.0F);
        viewBob(renderer, frame, camera).invert().transformPosition(point);
        camera.viewRotationMatrix.invert(new Matrix4f()).transformPosition(point);
        tip = renderer.getMainCamera().position().add(point.x, point.y, point.z);
        captureTime = Util.getMillis();
    }

    private static float handSpread(CameraRenderState camera) {
        float handScale = 1.0F / (float) Math.tan(Math.toRadians(camera.hudFov) / 2.0);
        return handScale / camera.projectionMatrix.m11();
    }

    private static Matrix4f viewBob(GameRenderer renderer, GameRenderState frame, CameraRenderState camera) {
        PoseStack bob = new PoseStack();
        GameRendererInvoker invoker = (GameRendererInvoker) renderer;
        invoker.thaumaturge$bobHurt(camera, bob);
        if (frame.optionsRenderState.bobView) {
            invoker.thaumaturge$bobView(camera, bob);
        }
        return bob.last().pose();
    }

    public static @Nullable Vec3 firstPersonTip(int casterId) {
        LocalPlayer player = Minecraft.getInstance().player;
        return player != null && player.getId() == casterId ? firstPersonTip() : null;
    }

    public static @Nullable Vec3 firstPersonTip() {
        if (tip == null || Util.getMillis() - captureTime > STALE_MS) {
            return null;
        }
        return tip;
    }
}
