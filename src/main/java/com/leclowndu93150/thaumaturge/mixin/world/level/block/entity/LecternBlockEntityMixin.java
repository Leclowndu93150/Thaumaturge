package com.leclowndu93150.thaumaturge.mixin.world.level.block.entity;

import com.leclowndu93150.thaumaturge.content.research.book.ThaumonomiconLectern;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.LecternBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(LecternBlockEntity.class)
public abstract class LecternBlockEntityMixin extends BlockEntity {
    @Unique
    private static final String THAUMATURGE$PAGE_KEY = "Page";

    protected LecternBlockEntityMixin(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        if (ThaumonomiconLectern.displays((LecternBlockEntity) (Object) this)) {
            return saveCustomOnly(registries);
        }
        CompoundTag tag = super.getUpdateTag(registries);
        tag.putInt(THAUMATURGE$PAGE_KEY, 0);
        return tag;
    }
}
