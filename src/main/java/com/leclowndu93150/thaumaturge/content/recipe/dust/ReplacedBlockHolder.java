package com.leclowndu93150.thaumaturge.content.recipe.dust;

import net.minecraft.world.level.block.state.BlockState;

public interface ReplacedBlockHolder {
    BlockState replacedBlock();

    void rememberReplaced(BlockState state);
}
