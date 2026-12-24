package com.leclowndu93150.thaumaturge.content.golem.press;

import com.leclowndu93150.thaumaturge.content.recipe.dust.ReplacedBlockHolder;
import com.leclowndu93150.thaumaturge.registry.TTBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public final class BlockEntityAnvilPlaceholder extends BlockEntity implements ReplacedBlockHolder {
    private static final String KEY_ANVIL = "anvil";

    private BlockState anvil = Blocks.ANVIL.defaultBlockState();

    public BlockEntityAnvilPlaceholder(BlockPos pos, BlockState state) {
        super(TTBlockEntities.ANVIL_PLACEHOLDER.get(), pos, state);
    }

    @Override
    public BlockState replacedBlock() {
        return anvil;
    }

    @Override
    public void rememberReplaced(BlockState state) {
        anvil = state;
        setChanged();
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.store(KEY_ANVIL, BlockState.CODEC, anvil);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        anvil = input.read(KEY_ANVIL, BlockState.CODEC).orElse(Blocks.ANVIL.defaultBlockState());
    }
}
