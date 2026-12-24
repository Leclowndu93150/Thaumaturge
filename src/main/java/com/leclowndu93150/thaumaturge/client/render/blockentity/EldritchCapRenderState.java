package com.leclowndu93150.thaumaturge.client.render.blockentity;

import java.util.List;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.core.Direction;
import org.jspecify.annotations.Nullable;

public final class EldritchCapRenderState extends BlockEntityRenderState {
    public List<Direction> eyes = List.of();
    public boolean outerLands;
    public @Nullable ItemStackRenderState eye;
}
