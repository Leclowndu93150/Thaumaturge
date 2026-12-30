package com.leclowndu93150.thaumaturge.client.render.blockentity;

import com.leclowndu93150.thaumaturge.TTIds;
import com.leclowndu93150.thaumaturge.content.research.book.ThaumonomiconLectern;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.BookModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.LecternRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.LecternBlock;
import net.minecraft.world.level.block.entity.LecternBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public final class ThaumonomiconLecternRenderer extends LecternRenderer {
    private static final ResourceLocation BOOK_TEXTURE = TTIds.rl("textures/entity/thaumonomicon_book.png");
    private static final float DESK_HEIGHT = 1.0625F;
    private static final float DESK_TILT = 67.5F;
    private static final float BOOK_DROP = -0.125F;
    private static final float LEFT_PAGE = 0.1F;
    private static final float RIGHT_PAGE = 0.9F;
    private static final float OPENNESS = 1.2F;

    private final BookModel book;

    public ThaumonomiconLecternRenderer(BlockEntityRendererProvider.Context context) {
        super(context);
        book = new BookModel(context.bakeLayer(ModelLayers.BOOK));
    }

    @Override
    public void render(
            LecternBlockEntity lectern,
            float partialTick,
            PoseStack poseStack,
            MultiBufferSource buffers,
            int light,
            int overlay) {
        BlockState state = lectern.getBlockState();
        if (!state.getValue(LecternBlock.HAS_BOOK) || !ThaumonomiconLectern.displays(lectern)) {
            super.render(lectern, partialTick, poseStack, buffers, light, overlay);
            return;
        }
        poseStack.pushPose();
        poseStack.translate(0.5F, DESK_HEIGHT, 0.5F);
        poseStack.mulPose(Axis.YP.rotationDegrees(
                -state.getValue(LecternBlock.FACING).getClockWise().toYRot()));
        poseStack.mulPose(Axis.ZP.rotationDegrees(DESK_TILT));
        poseStack.translate(0.0F, BOOK_DROP, 0.0F);
        book.setupAnim(0.0F, LEFT_PAGE, RIGHT_PAGE, OPENNESS);
        book.render(poseStack, buffers.getBuffer(RenderType.entitySolid(BOOK_TEXTURE)), light, overlay, -1);
        poseStack.popPose();
    }
}
