package com.leclowndu93150.thaumaturge.client.render.blockentity;

import com.leclowndu93150.thaumaturge.TTIds;
import com.leclowndu93150.thaumaturge.content.research.book.ThaumonomiconLectern;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.object.book.BookModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.LecternRenderer;
import net.minecraft.client.renderer.blockentity.state.LecternRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.LecternBlockEntity;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public final class ThaumonomiconLecternRenderer extends LecternRenderer {
    private static final Identifier BOOK_TEXTURE = TTIds.rl("textures/entity/thaumonomicon_book.png");
    private static final BookModel.State OPEN = BookModel.State.forAnimation(0.0F, 0.1F, 0.9F, 1.2F);
    private static final float DESK_HEIGHT = 1.0625F;
    private static final float DESK_TILT = 67.5F;
    private static final float BOOK_DROP = -0.125F;

    private final BookModel book;

    public ThaumonomiconLecternRenderer(BlockEntityRendererProvider.Context context) {
        super(context);
        book = new BookModel(context.bakeLayer(ModelLayers.BOOK));
    }

    @Override
    public LecternRenderState createRenderState() {
        return new State();
    }

    @Override
    public void extractRenderState(LecternBlockEntity lectern, LecternRenderState state, float partialTicks, Vec3 camera, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        super.extractRenderState(lectern, state, partialTicks, camera, breakProgress);
        if (state instanceof State ours) {
            ours.thaumonomicon = ThaumonomiconLectern.displays(lectern);
        }
    }

    @Override
    public void submit(LecternRenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
        if (!state.hasBook || !(state instanceof State ours) || !ours.thaumonomicon) {
            super.submit(state, poseStack, collector, camera);
            return;
        }
        poseStack.pushPose();
        poseStack.translate(0.5F, DESK_HEIGHT, 0.5F);
        poseStack.mulPose(Axis.YP.rotationDegrees(-state.yRot));
        poseStack.mulPose(Axis.ZP.rotationDegrees(DESK_TILT));
        poseStack.translate(0.0F, BOOK_DROP, 0.0F);
        collector.submitModel(book, OPEN, poseStack, BOOK_TEXTURE, state.lightCoords, OverlayTexture.NO_OVERLAY, 0, state.breakProgress);
        poseStack.popPose();
    }

    private static final class State extends LecternRenderState {
        private boolean thaumonomicon;
    }
}
