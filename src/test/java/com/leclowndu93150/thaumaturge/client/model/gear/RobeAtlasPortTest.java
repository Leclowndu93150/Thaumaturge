package com.leclowndu93150.thaumaturge.client.model.gear;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.awt.image.BufferedImage;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.nio.file.Path;
import java.util.List;
import javax.imageio.ImageIO;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import org.junit.jupiter.api.Test;

class RobeAtlasPortTest {
    @Test
    void allRobeLayersBakeWithTheirAuthoredPartChainsAndPropPoses() {
        ModelPart head = RobeArmorModel.createHead().bakeRoot();
        assertNotNull(new RobeArmorModel(head));
        assertNotNull(head.getChild("head").getChild("hood_brow"));
        assertNotNull(head.getChild("head")
                .getChild("peak_upper")
                .getChild("peak_middle")
                .getChild("peak_tip"));

        ModelPart chest = RobeArmorModel.createChest().bakeRoot();
        assertNotNull(new RobeArmorModel(chest));
        ModelPart body = chest.getChild("body");
        assertNotNull(body.getChild("front").getChild("front_end"));
        assertNotNull(body.getChild("tail_right").getChild("tail_right_end"));
        assertNotNull(body.getChild("tail_left").getChild("tail_left_end"));
        assertNotNull(body.getChild("book"));
        assertNotNull(body.getChild("scroll"));
        for (String side : List.of("right", "left")) {
            ModelPart pauldron = chest.getChild(side + "_arm").getChild("pauldron_" + side);
            assertNotNull(pauldron.getChild("lame_low_" + side));
        }

        ModelPart legs = RobeArmorModel.createLegs().bakeRoot();
        assertNotNull(new RobeArmorModel(legs));
        assertNotNull(legs.getChild("right_leg"));
        assertNotNull(legs.getChild("left_leg"));
    }

    @Test
    void robeAtlasesAndBakedHoodUvMatchTheirNativeMaterialLayouts() throws Exception {
        Path resources =
                Path.of(System.getProperty("thaumaturge.testResourceRoot"), "assets/thaumaturge/textures/models/armor");
        BufferedImage cultist =
                ImageIO.read(resources.resolve("cultist_robe_layer_1.png").toFile());
        BufferedImage cultistLeggings =
                ImageIO.read(resources.resolve("cultist_robe_layer_2.png").toFile());
        BufferedImage robes =
                ImageIO.read(resources.resolve("robes_layer_1.png").toFile());
        BufferedImage voidRobe =
                ImageIO.read(resources.resolve("void_robe_layer_1.png").toFile());
        BufferedImage voidRobeLeggings =
                ImageIO.read(resources.resolve("void_robe_layer_2.png").toFile());
        BufferedImage voidOverlay =
                ImageIO.read(resources.resolve("void_robe_layer_1_over.png").toFile());
        BufferedImage voidOverlayLeggings =
                ImageIO.read(resources.resolve("void_robe_layer_2_over.png").toFile());
        assertEquals(128, cultist.getWidth());
        assertEquals(128, cultist.getHeight());
        assertEquals(128, cultistLeggings.getWidth());
        assertEquals(128, cultistLeggings.getHeight());
        assertEquals(128, robes.getWidth());
        assertEquals(128, robes.getHeight());
        assertEquals(256, voidRobe.getWidth());
        assertEquals(384, voidRobe.getHeight());
        assertEquals(256, voidRobeLeggings.getWidth());
        assertEquals(384, voidRobeLeggings.getHeight());
        assertEquals(256, voidOverlay.getWidth());
        assertEquals(384, voidOverlay.getHeight());
        assertEquals(256, voidOverlayLeggings.getWidth());
        assertEquals(384, voidOverlayLeggings.getHeight());
        assertEquals(0xFF1D1E20, cultist.getRGB(58, 0));
        assertEquals(0xFF05040A, voidRobe.getRGB(27, 29));
        assertEquals(0xFF757575, voidOverlay.getRGB(63, 25));

        ModelPart hood = RobeArmorModel.createHead().bakeRoot().getChild("head");
        Object hoodCube = firstCube(hood);
        UvBounds uv = uvBounds(hoodCube);
        assertEquals(0.0F / 128.0F, uv.minU, 0.0001F);
        assertEquals(38.0F / 128.0F, uv.maxU, 0.0001F);
        assertEquals(0.0F / 192.0F, uv.minV, 0.0001F);
        assertEquals(19.0F / 192.0F, uv.maxV, 0.0001F);
        cultist.flush();
        cultistLeggings.flush();
        robes.flush();
        voidRobe.flush();
        voidRobeLeggings.flush();
        voidOverlay.flush();
        voidOverlayLeggings.flush();
    }

    @Test
    void tailAnimationMatchesSourceInputsAndResetsBetweenPoses() {
        ModelPart root = RobeArmorModel.createChest().bakeRoot();
        RobeArmorModel model = new RobeArmorModel(root);
        ModelPart body = root.getChild("body");
        ModelPart rightTail = body.getChild("tail_right");
        ModelPart rightHem = rightTail.getChild("tail_right_end");
        LivingEntity entity = mock(LivingEntity.class);
        when(entity.isCrouching()).thenReturn(false);
        when(entity.isFallFlying()).thenReturn(false);
        when(entity.isVisuallySwimming()).thenReturn(false);

        float limbSwing = 0.8F;
        float speed = 0.75F;
        float age = 12.0F;
        model.setupAnim(entity, limbSwing, speed, age, 0.0F, 0.0F);
        assertSourcePose(model, body, rightTail, rightHem, limbSwing, speed, age, false, false, false);
        float firstTailPitch = rightTail.xRot;
        float firstHemPitch = rightHem.xRot;

        model.setupAnim(entity, limbSwing, speed, age, 0.0F, 0.0F);
        assertEquals(firstTailPitch, rightTail.xRot, 0.0001F);
        assertEquals(firstHemPitch, rightHem.xRot, 0.0001F);

        when(entity.isCrouching()).thenReturn(true);
        when(entity.isFallFlying()).thenReturn(true);
        model.setupAnim(entity, limbSwing, speed, age, 0.0F, 0.0F);
        assertSourcePose(model, body, rightTail, rightHem, limbSwing, speed, age, true, true, false);

        when(entity.isCrouching()).thenReturn(false);
        when(entity.isFallFlying()).thenReturn(false);
        when(entity.isVisuallySwimming()).thenReturn(true);
        model.setupAnim(entity, limbSwing, speed, age, 0.0F, 0.0F);
        assertSourcePose(model, body, rightTail, rightHem, limbSwing, speed, age, false, false, true);
    }

    private static void assertSourcePose(
            RobeArmorModel model,
            ModelPart body,
            ModelPart tail,
            ModelPart hem,
            float limbSwing,
            float speed,
            float age,
            boolean crouching,
            boolean fallFlying,
            boolean swimming) {
        float clampedSpeed = Mth.clamp(speed, 0.0F, 1.0F);
        float stride = Math.abs(Mth.cos(limbSwing * 0.6662F)) * clampedSpeed;
        float flutter = Mth.sin(age * 0.16F) * (0.012F + clampedSpeed * 0.028F);
        float trailing = fallFlying || swimming ? 0.65F : 0.0F;
        float backLeg = Math.max(0.0F, model.rightLeg.xRot);
        float expectedTail = 0.1F + backLeg - body.xRot + stride * 0.1F + flutter + trailing;
        float expectedHem = 0.08F + stride * 0.12F + flutter * 1.5F;
        assertEquals(expectedTail, tail.xRot, 0.0001F);
        assertEquals(expectedHem, hem.xRot, 0.0001F);
    }

    private static Object firstCube(ModelPart part) throws Exception {
        return cubeAt(part, 0);
    }

    private static Object cubeAt(ModelPart part, int index) throws Exception {
        Field cubesField = ModelPart.class.getDeclaredField("cubes");
        cubesField.setAccessible(true);
        return ((List<?>) cubesField.get(part)).get(index);
    }

    private static UvBounds uvBounds(Object cube) throws Exception {
        Field polygonsField = cube.getClass().getDeclaredField("polygons");
        polygonsField.setAccessible(true);
        Object polygons = polygonsField.get(cube);
        float minU = Float.POSITIVE_INFINITY;
        float maxU = Float.NEGATIVE_INFINITY;
        float minV = Float.POSITIVE_INFINITY;
        float maxV = Float.NEGATIVE_INFINITY;
        for (int polygonIndex = 0; polygonIndex < Array.getLength(polygons); polygonIndex++) {
            Object polygon = Array.get(polygons, polygonIndex);
            Field verticesField = polygon.getClass().getDeclaredField("vertices");
            verticesField.setAccessible(true);
            Object vertices = verticesField.get(polygon);
            for (int vertexIndex = 0; vertexIndex < Array.getLength(vertices); vertexIndex++) {
                Object vertex = Array.get(vertices, vertexIndex);
                Field uField = vertex.getClass().getDeclaredField("u");
                Field vField = vertex.getClass().getDeclaredField("v");
                uField.setAccessible(true);
                vField.setAccessible(true);
                minU = Math.min(minU, uField.getFloat(vertex));
                maxU = Math.max(maxU, uField.getFloat(vertex));
                minV = Math.min(minV, vField.getFloat(vertex));
                maxV = Math.max(maxV, vField.getFloat(vertex));
            }
        }
        return new UvBounds(minU, maxU, minV, maxV);
    }

    private record UvBounds(float minU, float maxU, float minV, float maxV) {}
}
