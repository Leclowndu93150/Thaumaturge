package com.leclowndu93150.thaumaturge.client.render;

import com.leclowndu93150.thaumaturge.compat.iris.IrisCompat;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.function.Function;
import net.minecraft.Util;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;

public final class TTRenderTypes {
    private static final int BUFFER = 1536;
    private static final float NON_ZERO_ALPHA_TEST = 0.0001F;
    private static final float IRIS_PARTICLE_ALPHA_TEST = 0.1F;

    // Vanilla's NO_DEPTH_TEST leaves the current depth test state alone.
    private static final RenderStateShard.DepthTestStateShard DISABLED_DEPTH_TEST =
            new RenderStateShard.DepthTestStateShard("tt_disabled_depth_test", 519) {
                @Override
                public void setupRenderState() {
                    RenderSystem.disableDepthTest();
                }

                @Override
                public void clearRenderState() {
                    RenderSystem.enableDepthTest();
                }
            };

    private static final RenderStateShard.ShaderStateShard PARTICLE_SHADER =
            new RenderStateShard.ShaderStateShard(TTShaders::fx);
    private static final RenderStateShard.ShaderStateShard PARTICLE_ALPHA_TEST_SHADER =
            new RenderStateShard.ShaderStateShard(TTShaders::fxAlphaTest);
    private static final RenderStateShard.ShaderStateShard POSITION_TEX_COLOR_SHADER =
            new RenderStateShard.ShaderStateShard(GameRenderer::getPositionTexColorShader);
    private static final RenderStateShard.ShaderStateShard OCCLUDING_EFFECT_SHADER =
            new RenderStateShard.ShaderStateShard(TTShaders::occludingEffect);
    private static final RenderStateShard.ShaderStateShard ENTITY_FLAT_SHADER =
            new RenderStateShard.ShaderStateShard(TTShaders::entityFlat);
    private static final RenderStateShard.OverlayStateShard OVERLAY = new RenderStateShard.OverlayStateShard(true);
    private static final RenderStateShard.LayeringStateShard FX_ALPHA_TEST = new RenderStateShard.LayeringStateShard(
            "tt_fx_alpha_test",
            () -> IrisCompat.setParticleAlphaTest(NON_ZERO_ALPHA_TEST),
            () -> IrisCompat.setParticleAlphaTest(IRIS_PARTICLE_ALPHA_TEST));

    private static final Function<ResourceLocation, RenderType> FX_ADDITIVE = Util.memoize(texture -> particle(
            "tt_fx_additive",
            texture,
            RenderStateShard.ADDITIVE_TRANSPARENCY,
            RenderStateShard.LEQUAL_DEPTH_TEST,
            RenderStateShard.COLOR_WRITE,
            false));
    private static final Function<ResourceLocation, RenderType> FX_ADDITIVE_BLURRED = Util.memoize(texture -> particle(
            "tt_fx_additive_blurred",
            texture,
            PARTICLE_SHADER,
            RenderStateShard.ADDITIVE_TRANSPARENCY,
            RenderStateShard.LEQUAL_DEPTH_TEST,
            RenderStateShard.COLOR_WRITE,
            false,
            true));
    private static final Function<ResourceLocation, RenderType> FX_ALPHA_ADDITIVE = Util.memoize(texture -> particle(
            "tt_fx_alpha_additive",
            texture,
            PARTICLE_SHADER,
            RenderStateShard.LIGHTNING_TRANSPARENCY,
            RenderStateShard.LEQUAL_DEPTH_TEST,
            RenderStateShard.COLOR_WRITE,
            false,
            false));
    private static final Function<ResourceLocation, RenderType> FX_ALPHA_ADDITIVE_BLURRED =
            Util.memoize(texture -> particle(
                    "tt_fx_alpha_additive_blurred",
                    texture,
                    PARTICLE_SHADER,
                    RenderStateShard.LIGHTNING_TRANSPARENCY,
                    RenderStateShard.LEQUAL_DEPTH_TEST,
                    RenderStateShard.COLOR_WRITE,
                    false,
                    true));
    private static final Function<ResourceLocation, RenderType> FX_ADDITIVE_ALPHA_TEST =
            Util.memoize(texture -> particle(
                    "tt_fx_additive_alpha_test",
                    texture,
                    PARTICLE_ALPHA_TEST_SHADER,
                    RenderStateShard.ADDITIVE_TRANSPARENCY,
                    RenderStateShard.LEQUAL_DEPTH_TEST,
                    RenderStateShard.COLOR_WRITE,
                    false,
                    false));
    private static final Function<ResourceLocation, RenderType> FX_TRANSLUCENT = Util.memoize(texture -> particle(
            "tt_fx_translucent",
            texture,
            RenderStateShard.TRANSLUCENT_TRANSPARENCY,
            RenderStateShard.LEQUAL_DEPTH_TEST,
            RenderStateShard.COLOR_WRITE,
            true));
    private static final Function<ResourceLocation, RenderType> FX_TRANSLUCENT_BLURRED =
            Util.memoize(texture -> particle(
                    "tt_fx_translucent_blurred",
                    texture,
                    PARTICLE_SHADER,
                    RenderStateShard.TRANSLUCENT_TRANSPARENCY,
                    RenderStateShard.LEQUAL_DEPTH_TEST,
                    RenderStateShard.COLOR_WRITE,
                    true,
                    true));
    private static final Function<ResourceLocation, RenderType> FX_ADDITIVE_NO_DEPTH = Util.memoize(texture -> particle(
            "tt_fx_additive_no_depth",
            texture,
            RenderStateShard.ADDITIVE_TRANSPARENCY,
            DISABLED_DEPTH_TEST,
            RenderStateShard.COLOR_WRITE,
            false));
    private static final Function<ResourceLocation, RenderType> FX_ALPHA_ADDITIVE_NO_DEPTH =
            Util.memoize(texture -> particle(
                    "tt_fx_alpha_additive_no_depth",
                    texture,
                    RenderStateShard.LIGHTNING_TRANSPARENCY,
                    DISABLED_DEPTH_TEST,
                    RenderStateShard.COLOR_WRITE,
                    false));
    private static final Function<ResourceLocation, RenderType> FX_TRANSLUCENT_NO_DEPTH =
            Util.memoize(texture -> particle(
                    "tt_fx_translucent_no_depth",
                    texture,
                    RenderStateShard.TRANSLUCENT_TRANSPARENCY,
                    DISABLED_DEPTH_TEST,
                    RenderStateShard.COLOR_WRITE,
                    true));
    private static final Function<ResourceLocation, RenderType> FX_TRANSLUCENT_DEPTH = Util.memoize(texture -> particle(
            "tt_fx_translucent_depth",
            texture,
            RenderStateShard.TRANSLUCENT_TRANSPARENCY,
            RenderStateShard.LEQUAL_DEPTH_TEST,
            RenderStateShard.COLOR_DEPTH_WRITE,
            false));

    private static final Function<ResourceLocation, RenderType> ADDITIVE_TEXTURED = Util.memoize(texture -> textured(
            "tt_additive_textured",
            texture,
            RenderStateShard.ADDITIVE_TRANSPARENCY,
            RenderStateShard.LEQUAL_DEPTH_TEST,
            false));
    private static final Function<ResourceLocation, RenderType> SRC_ALPHA_ADDITIVE_TEXTURED =
            Util.memoize(texture -> textured(
                    "tt_src_alpha_additive_textured",
                    texture,
                    RenderStateShard.LIGHTNING_TRANSPARENCY,
                    RenderStateShard.LEQUAL_DEPTH_TEST,
                    false));
    private static final Function<ResourceLocation, RenderType> TRANSLUCENT_TEXTURED = Util.memoize(texture -> textured(
            "tt_translucent_textured",
            texture,
            RenderStateShard.TRANSLUCENT_TRANSPARENCY,
            RenderStateShard.LEQUAL_DEPTH_TEST,
            true));
    private static final Function<ResourceLocation, RenderType> TRANSLUCENT_TEXTURED_NO_DEPTH =
            Util.memoize(texture -> textured(
                    "tt_translucent_textured_no_depth",
                    texture,
                    RenderStateShard.TRANSLUCENT_TRANSPARENCY,
                    DISABLED_DEPTH_TEST,
                    true));
    private static final Function<ResourceLocation, RenderType> ADDITIVE_TEXTURED_NO_DEPTH =
            Util.memoize(texture -> textured(
                    "tt_additive_textured_no_depth",
                    texture,
                    RenderStateShard.ADDITIVE_TRANSPARENCY,
                    DISABLED_DEPTH_TEST,
                    false));
    private static final Function<ResourceLocation, RenderType> SRC_ALPHA_ADDITIVE_TEXTURED_NO_DEPTH =
            Util.memoize(texture -> textured(
                    "tt_src_alpha_additive_textured_no_depth",
                    texture,
                    RenderStateShard.LIGHTNING_TRANSPARENCY,
                    DISABLED_DEPTH_TEST,
                    false));

    private static final Function<ResourceLocation, RenderType> ENTITY_CUTOUT_FLAT = Util.memoize(
            texture -> litFlat("tt_entity_cutout_flat", texture, null, RenderStateShard.COLOR_DEPTH_WRITE, false));
    private static final Function<ResourceLocation, RenderType> OCCLUDING_EFFECT =
            Util.memoize(texture -> RenderType.create(
                    "tt_occluding_effect",
                    DefaultVertexFormat.NEW_ENTITY,
                    VertexFormat.Mode.QUADS,
                    BUFFER,
                    false,
                    true,
                    RenderType.CompositeState.builder()
                            .setShaderState(OCCLUDING_EFFECT_SHADER)
                            .setTextureState(new RenderStateShard.TextureStateShard(texture, false, false))
                            .setTransparencyState(RenderStateShard.TRANSLUCENT_TRANSPARENCY)
                            .setDepthTestState(RenderStateShard.LEQUAL_DEPTH_TEST)
                            .setWriteMaskState(RenderStateShard.COLOR_DEPTH_WRITE)
                            .setCullState(RenderStateShard.NO_CULL)
                            .setOverlayState(OVERLAY)
                            .createCompositeState(false)));
    private static final Function<ResourceLocation, RenderType> ENTITY_TRANSLUCENT_FLAT =
            Util.memoize(texture -> litFlat(
                    "tt_entity_translucent_flat",
                    texture,
                    RenderStateShard.TRANSLUCENT_TRANSPARENCY,
                    RenderStateShard.COLOR_WRITE,
                    true));
    private static final Function<ResourceLocation, RenderType> ENTITY_ADDITIVE_EMISSIVE = Util.memoize(texture -> flat(
            "tt_entity_additive_emissive",
            texture,
            RenderStateShard.ADDITIVE_TRANSPARENCY,
            RenderStateShard.LEQUAL_DEPTH_TEST,
            RenderStateShard.COLOR_WRITE,
            false));
    private static final Function<ResourceLocation, RenderType> ENTITY_TRANSLUCENT_NO_DEPTH =
            Util.memoize(texture -> flat(
                    "tt_entity_translucent_no_depth",
                    texture,
                    RenderStateShard.TRANSLUCENT_TRANSPARENCY,
                    RenderStateShard.NO_DEPTH_TEST,
                    RenderStateShard.COLOR_WRITE,
                    true));
    private static final Function<ResourceLocation, RenderType> ENTITY_TRANSLUCENT_NO_DEPTH_WRITE =
            Util.memoize(texture -> flat(
                    "tt_entity_translucent_no_depth_write",
                    texture,
                    RenderStateShard.TRANSLUCENT_TRANSPARENCY,
                    RenderStateShard.LEQUAL_DEPTH_TEST,
                    RenderStateShard.COLOR_WRITE,
                    true));
    private static final Function<ResourceLocation, RenderType> TAINTED_SWIRL_NO_DEPTH = Util.memoize(texture -> flat(
            "tt_tainted_swirl_no_depth",
            texture,
            RenderStateShard.TRANSLUCENT_TRANSPARENCY,
            RenderStateShard.LEQUAL_DEPTH_TEST,
            RenderStateShard.COLOR_WRITE,
            false));

    public static final RenderType SPARKLE = RenderType.create(
            "tt_sparkle",
            DefaultVertexFormat.POSITION_COLOR,
            VertexFormat.Mode.TRIANGLES,
            BUFFER,
            false,
            false,
            RenderType.CompositeState.builder()
                    .setShaderState(RenderStateShard.RENDERTYPE_LIGHTNING_SHADER)
                    .setTransparencyState(RenderStateShard.LIGHTNING_TRANSPARENCY)
                    .setDepthTestState(RenderStateShard.LEQUAL_DEPTH_TEST)
                    .setWriteMaskState(RenderStateShard.COLOR_WRITE)
                    .setCullState(RenderStateShard.NO_CULL)
                    .createCompositeState(false));

    public static final RenderType SPARKLE_CULLED = RenderType.create(
            "tt_sparkle_culled",
            DefaultVertexFormat.POSITION_COLOR,
            VertexFormat.Mode.TRIANGLES,
            BUFFER,
            false,
            false,
            RenderType.CompositeState.builder()
                    .setShaderState(RenderStateShard.RENDERTYPE_LIGHTNING_SHADER)
                    .setTransparencyState(RenderStateShard.LIGHTNING_TRANSPARENCY)
                    .setDepthTestState(RenderStateShard.LEQUAL_DEPTH_TEST)
                    .setWriteMaskState(RenderStateShard.COLOR_WRITE)
                    .createCompositeState(false));

    private TTRenderTypes() {}

    public static RenderType fxAdditive(ResourceLocation texture) {
        return FX_ADDITIVE.apply(texture);
    }

    public static RenderType fxAdditiveBlurred(ResourceLocation texture) {
        return FX_ADDITIVE_BLURRED.apply(texture);
    }

    public static RenderType fxAlphaAdditive(ResourceLocation texture) {
        return FX_ALPHA_ADDITIVE.apply(texture);
    }

    public static RenderType fxAlphaAdditiveBlurred(ResourceLocation texture) {
        return FX_ALPHA_ADDITIVE_BLURRED.apply(texture);
    }

    public static RenderType fxAdditiveAlphaTest(ResourceLocation texture) {
        return FX_ADDITIVE_ALPHA_TEST.apply(texture);
    }

    public static RenderType fxTranslucent(ResourceLocation texture) {
        return FX_TRANSLUCENT.apply(texture);
    }

    public static RenderType fxTranslucentBlurred(ResourceLocation texture) {
        return FX_TRANSLUCENT_BLURRED.apply(texture);
    }

    public static RenderType fxAdditiveNoDepth(ResourceLocation texture) {
        return FX_ADDITIVE_NO_DEPTH.apply(texture);
    }

    public static RenderType fxAlphaAdditiveNoDepth(ResourceLocation texture) {
        return FX_ALPHA_ADDITIVE_NO_DEPTH.apply(texture);
    }

    public static RenderType fxTranslucentNoDepth(ResourceLocation texture) {
        return FX_TRANSLUCENT_NO_DEPTH.apply(texture);
    }

    public static RenderType fxTranslucentDepth(ResourceLocation texture) {
        return FX_TRANSLUCENT_DEPTH.apply(texture);
    }

    public static RenderType additiveTextured(ResourceLocation texture) {
        return ADDITIVE_TEXTURED.apply(texture);
    }

    public static RenderType srcAlphaAdditiveTextured(ResourceLocation texture) {
        return SRC_ALPHA_ADDITIVE_TEXTURED.apply(texture);
    }

    public static RenderType translucentTextured(ResourceLocation texture) {
        return TRANSLUCENT_TEXTURED.apply(texture);
    }

    public static RenderType translucentTexturedNoDepth(ResourceLocation texture) {
        return TRANSLUCENT_TEXTURED_NO_DEPTH.apply(texture);
    }

    public static RenderType additiveTexturedNoDepth(ResourceLocation texture) {
        return ADDITIVE_TEXTURED_NO_DEPTH.apply(texture);
    }

    public static RenderType srcAlphaAdditiveTexturedNoDepth(ResourceLocation texture) {
        return SRC_ALPHA_ADDITIVE_TEXTURED_NO_DEPTH.apply(texture);
    }

    public static RenderType entityCutoutFlat(ResourceLocation texture) {
        return ENTITY_CUTOUT_FLAT.apply(texture);
    }

    public static RenderType occludingEffect(ResourceLocation texture) {
        return OCCLUDING_EFFECT.apply(texture);
    }

    public static RenderType entityTranslucentFlat(ResourceLocation texture) {
        return ENTITY_TRANSLUCENT_FLAT.apply(texture);
    }

    public static RenderType entityAdditiveEmissive(ResourceLocation texture) {
        return ENTITY_ADDITIVE_EMISSIVE.apply(texture);
    }

    public static RenderType entityTranslucentNoDepth(ResourceLocation texture) {
        return ENTITY_TRANSLUCENT_NO_DEPTH.apply(texture);
    }

    public static RenderType entityTranslucentNoDepthWrite(ResourceLocation texture) {
        return ENTITY_TRANSLUCENT_NO_DEPTH_WRITE.apply(texture);
    }

    public static RenderType taintedSwirlNoDepth(ResourceLocation texture) {
        return TAINTED_SWIRL_NO_DEPTH.apply(texture);
    }

    private static RenderType particle(
            String name,
            ResourceLocation texture,
            RenderStateShard.TransparencyStateShard transparency,
            RenderStateShard.DepthTestStateShard depthTest,
            RenderStateShard.WriteMaskStateShard writeMask,
            boolean sort) {
        return particle(name, texture, PARTICLE_SHADER, transparency, depthTest, writeMask, sort, false);
    }

    private static RenderType particle(
            String name,
            ResourceLocation texture,
            RenderStateShard.ShaderStateShard shader,
            RenderStateShard.TransparencyStateShard transparency,
            RenderStateShard.DepthTestStateShard depthTest,
            RenderStateShard.WriteMaskStateShard writeMask,
            boolean sort,
            boolean blur) {
        return RenderType.create(
                name,
                DefaultVertexFormat.PARTICLE,
                VertexFormat.Mode.QUADS,
                BUFFER,
                false,
                sort,
                RenderType.CompositeState.builder()
                        .setShaderState(shader)
                        .setTextureState(new RenderStateShard.TextureStateShard(texture, blur, false))
                        .setTransparencyState(transparency)
                        .setDepthTestState(depthTest)
                        .setWriteMaskState(writeMask)
                        .setCullState(RenderStateShard.NO_CULL)
                        .setLightmapState(RenderStateShard.LIGHTMAP)
                        .setLayeringState(FX_ALPHA_TEST)
                        .createCompositeState(false));
    }

    private static RenderType textured(
            String name,
            ResourceLocation texture,
            RenderStateShard.TransparencyStateShard transparency,
            RenderStateShard.DepthTestStateShard depthTest,
            boolean sort) {
        return RenderType.create(
                name,
                DefaultVertexFormat.POSITION_TEX_COLOR,
                VertexFormat.Mode.QUADS,
                BUFFER,
                false,
                sort,
                RenderType.CompositeState.builder()
                        .setShaderState(POSITION_TEX_COLOR_SHADER)
                        .setTextureState(new RenderStateShard.TextureStateShard(texture, false, false))
                        .setTransparencyState(transparency)
                        .setDepthTestState(depthTest)
                        .setWriteMaskState(RenderStateShard.COLOR_WRITE)
                        .setCullState(RenderStateShard.NO_CULL)
                        .createCompositeState(false));
    }

    private static RenderType flat(
            String name,
            ResourceLocation texture,
            RenderStateShard.TransparencyStateShard transparency,
            RenderStateShard.DepthTestStateShard depthTest,
            RenderStateShard.WriteMaskStateShard writeMask,
            boolean sort) {
        return flatType(
                name,
                sort,
                flatState(
                        RenderStateShard.RENDERTYPE_ENTITY_TRANSLUCENT_EMISSIVE_SHADER,
                        texture,
                        transparency,
                        depthTest,
                        writeMask));
    }

    private static RenderType litFlat(
            String name,
            ResourceLocation texture,
            RenderStateShard.TransparencyStateShard transparency,
            RenderStateShard.WriteMaskStateShard writeMask,
            boolean sort) {
        return flatType(
                name,
                sort,
                flatState(ENTITY_FLAT_SHADER, texture, transparency, RenderStateShard.LEQUAL_DEPTH_TEST, writeMask)
                        .setLightmapState(RenderStateShard.LIGHTMAP));
    }

    private static RenderType.CompositeState.CompositeStateBuilder flatState(
            RenderStateShard.ShaderStateShard shader,
            ResourceLocation texture,
            RenderStateShard.TransparencyStateShard transparency,
            RenderStateShard.DepthTestStateShard depthTest,
            RenderStateShard.WriteMaskStateShard writeMask) {
        RenderType.CompositeState.CompositeStateBuilder builder = RenderType.CompositeState.builder()
                .setShaderState(shader)
                .setTextureState(new RenderStateShard.TextureStateShard(texture, false, false))
                .setDepthTestState(depthTest)
                .setWriteMaskState(writeMask)
                .setCullState(RenderStateShard.NO_CULL)
                .setOverlayState(OVERLAY);
        if (transparency != null) {
            builder.setTransparencyState(transparency);
        }
        return builder;
    }

    private static RenderType flatType(
            String name, boolean sort, RenderType.CompositeState.CompositeStateBuilder builder) {
        return RenderType.create(
                name,
                DefaultVertexFormat.NEW_ENTITY,
                VertexFormat.Mode.QUADS,
                BUFFER,
                false,
                sort,
                builder.createCompositeState(false));
    }
}
