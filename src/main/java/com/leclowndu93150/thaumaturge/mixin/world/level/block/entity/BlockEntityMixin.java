package com.leclowndu93150.thaumaturge.mixin.world.level.block.entity;

import com.leclowndu93150.thaumaturge.content.research.book.ThaumonomiconLectern;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.LecternBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BlockEntity.class)
public abstract class BlockEntityMixin {
    @ModifyReturnValue(method = "getUpdatePacket", at = @At("RETURN"))
    private Packet<ClientGamePacketListener> thaumaturge$sendLectern(Packet<ClientGamePacketListener> original) {
        BlockEntity self = (BlockEntity) (Object) this;
        return original == null && self instanceof LecternBlockEntity
                ? ClientboundBlockEntityDataPacket.create(self)
                : original;
    }

    @ModifyReturnValue(method = "getUpdateTag", at = @At("RETURN"))
    private CompoundTag thaumaturge$writeLectern(CompoundTag original, HolderLookup.Provider registries) {
        return (BlockEntity) (Object) this instanceof LecternBlockEntity lectern
                ? ThaumonomiconLectern.writeUpdate(lectern, original, registries)
                : original;
    }
}
