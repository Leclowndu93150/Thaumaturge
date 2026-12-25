package com.leclowndu93150.thaumaturge.client.model;

import com.leclowndu93150.thaumaturge.api.aspect.AspectInstance;
import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import com.leclowndu93150.thaumaturge.api.essentia.EssentiaList;
import com.leclowndu93150.thaumaturge.api.essentia.IEssentiaJar;
import com.leclowndu93150.thaumaturge.client.render.blockentity.JarRenderer;
import com.leclowndu93150.thaumaturge.content.essentia.EssentiaTransportHelper;
import com.leclowndu93150.thaumaturge.registry.TTDataComponents;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.MapCodec;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.AbstractEndPortalRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.ARGB;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

public class JarItemSpecialRenderer implements SpecialModelRenderer<JarItemSpecialRenderer.JarFill> {
    private static final Direction LABEL_FACE = Direction.SOUTH;
    private static final int LABEL_TILT_SEED = 0;

    public record JarFill(@Nullable AspectInstance contents, int capacity, @Nullable Holder<IAspect> label) {
    }

    private final BakingContext context;

    public JarItemSpecialRenderer(BakingContext context) {
        this.context = context;
    }

    @Override
    public void submit(@Nullable JarFill fill, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, int i1, boolean b, int i2) {
        if (fill == null) {
            return;
        }
        AspectInstance contents = fill.contents();
        if (contents != null) {
            JarRenderer.submitFluid(contents.amount(), fill.capacity(), ARGB.opaque(contents.aspect().value().color()), lightCoords, context.sprites().get(JarRenderer.ANIMATED_GLOW_SPRITE), poseStack,
                    submitNodeCollector);
        }
        Holder<IAspect> label = fill.label();
        if (label != null) {
            JarRenderer.submitLabel(LABEL_FACE, LABEL_TILT_SEED, lightCoords, label.value().texture(), ARGB.opaque(label.value().color()), poseStack, submitNodeCollector);
        }
    }

    @Override
    public void getExtents(Consumer<Vector3fc> consumer) {
        AbstractEndPortalRenderer.getExtents(consumer);
    }

    @Override
    public @Nullable JarFill extractArgument(ItemStack itemStack) {
        EssentiaList essentia = itemStack.get(TTDataComponents.ESSENTIA_CONTENTS.get());
        AspectInstance contents = essentia == null || essentia.isEmpty() ? null : essentia.contents().entries().getFirst();
        Holder<IAspect> label = labelOf(itemStack);
        if (contents == null && label == null) {
            return null;
        }
        int capacity = itemStack.getItem() instanceof BlockItem blockItem && blockItem.getBlock() instanceof IEssentiaJar jar ? jar.jarCapacity() : IEssentiaJar.DEFAULT_CAPACITY;
        return new JarFill(contents, capacity, label);
    }

    private static @Nullable Holder<IAspect> labelOf(ItemStack stack) {
        ResourceKey<IAspect> key = stack.get(TTDataComponents.ASPECT_FILTER.get());
        Level level = Minecraft.getInstance().level;
        return key == null || level == null ? null : EssentiaTransportHelper.resolve(level, key);
    }

    public record Unbaked() implements SpecialModelRenderer.Unbaked<JarFill> {
        public static final MapCodec<Unbaked> MAP_CODEC = MapCodec.unit(Unbaked::new);

        @Override
        public @Nullable SpecialModelRenderer<JarFill> bake(BakingContext bakingContext) {
            return new JarItemSpecialRenderer(bakingContext);
        }

        @Override
        public MapCodec<? extends SpecialModelRenderer.Unbaked<JarFill>> type() {
            return MAP_CODEC;
        }
    }
}
