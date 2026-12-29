package com.leclowndu93150.thaumaturge.client.model.entity;

import com.leclowndu93150.thaumaturge.client.entity.TurretCrossbowRenderState;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class CrossbowModel extends EntityModel<TurretCrossbowRenderState> {
    private static final float FORK_SPREAD = 0.2F;
    private static final float LEVER_REST = -0.5F;
    private static final float LEVER_THROW = 0.75F;

    private final CrossbowRig rig;
    private final ModelPart loader;

    public CrossbowModel(ModelPart root) {
        super(root);
        rig = new CrossbowRig(root);
        loader = root.getChild(CrossbowRig.AIM).getChild(CrossbowRig.LOADER);
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition aim = CrossbowRig.addTo(mesh.getRoot());
        aim.addOrReplaceChild("body", CubeListBuilder.create().texOffs(8, 11).addBox(-2.0F, 0.0F, -6.0F, 4.0F, 2.0F, 13.0F).texOffs(0, 26).addBox(-2.0F, -5.0F, -6.0F, 4.0F, 5.0F, 9.0F).texOffs(51, 17)
                .addBox(-1.75F, 0.5F, 11.0F, 3.5F, 1.0F, 1.0F), PartPose.ZERO);
        CubeListBuilder fork = CubeListBuilder.create().texOffs(42, 22).addBox(-0.75F, 0.25F, 0.0F, 1.5F, 1.5F, 6.0F).texOffs(0, 13).addBox(-1.0F, 0.0F, 5.25F, 2.0F, 2.0F, 1.0F);
        aim.addOrReplaceChild("fork_right", fork, PartPose.offsetAndRotation(-1.25F, 0.0F, 6.5F, 0.0F, -FORK_SPREAD, 0.0F));
        aim.addOrReplaceChild("fork_left", fork, PartPose.offsetAndRotation(1.25F, 0.0F, 6.5F, 0.0F, FORK_SPREAD, 0.0F));
        PartDefinition loader = aim.addOrReplaceChild(CrossbowRig.LOADER, CubeListBuilder.create().texOffs(51, 14).addBox(-2.25F, -8.75F, -0.75F, 4.5F, 1.5F, 1.5F),
                PartPose.offsetAndRotation(0.0F, 0.25F, 0.0F, LEVER_REST, 0.0F, 0.0F));
        CubeListBuilder lever = CubeListBuilder.create().texOffs(46, 9).addBox(-0.5F, -9.5F, -0.75F, 1.0F, 11.0F, 1.5F).texOffs(51, 9).addBox(-0.75F, -1.25F, -1.25F, 1.5F, 2.5F, 2.5F);
        loader.addOrReplaceChild("lever_right", lever, PartPose.offset(-2.75F, 0.0F, 0.0F));
        loader.addOrReplaceChild("lever_left", lever, PartPose.offset(2.75F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, CrossbowRig.TEXTURE_SIZE, CrossbowRig.TEXTURE_SIZE);
    }

    @Override
    public void setupAnim(TurretCrossbowRenderState state) {
        super.setupAnim(state);
        rig.aimAt(state.yRot, state.xRot);
        rig.showArrow(state.loaded);
        rig.flexBow(state.shotProgress);
        rig.foldLegs(state.ridingMinecart);
        loader.xRot = LEVER_REST + LEVER_THROW * CrossbowRig.loaderStroke(state.shotProgress, state.loadProgress);
    }
}
