package com.leclowndu93150.thaumaturge.client.model.entity;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import net.minecraft.client.model.geom.ModelPart;
import org.junit.jupiter.api.Test;

final class CrossbowModelTest {
    @Test
    void bakedModelHasEveryPartItAnimates() {
        ModelPart root = CrossbowModel.createLayer().bakeRoot();
        CrossbowModel model = new CrossbowModel(root);

        assertSame(root, model.root());
        assertNotNull(root.getChild("leg0"));
        assertNotNull(root.getChild("shoe0"));
        assertNotNull(root.getChild("aim").getChild("loader"));
        assertNotNull(root.getChild("aim").getChild("arrow"));
        assertNotNull(root.getChild("aim")
                .getChild("bow_left")
                .getChild("limb")
                .getChild("nock")
                .getChild("string"));
    }
}
