package com.leclowndu93150.thaumaturge.content.aura.node;

import com.leclowndu93150.thaumaturge.TTIds;
import com.leclowndu93150.thaumaturge.api.aura.AuraHelper;
import com.leclowndu93150.thaumaturge.api.capability.PlayerResearchAccess;
import com.leclowndu93150.thaumaturge.api.nodes.NodeType;
import com.leclowndu93150.thaumaturge.content.item.PrimordialPearlItem;
import com.leclowndu93150.thaumaturge.content.taint.flux.PhysicalFlux;
import com.leclowndu93150.thaumaturge.content.taint.spread.TaintOrigins;
import com.leclowndu93150.thaumaturge.registry.TTBlockEntities;
import com.leclowndu93150.thaumaturge.registry.TTBlocks;
import com.leclowndu93150.thaumaturge.registry.TTItems;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

public final class BlockNode extends Block implements EntityBlock, SimpleWaterloggedBlock {
    public static final MapCodec<BlockNode> CODEC = simpleCodec(BlockNode::new);
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;

    private static final VoxelShape SHAPE = box(4.8, 4.8, 4.8, 11.2, 11.2, 11.2);
    private static final float PRIMORDIAL_PEARL_FLUX_POLLUTION = 25.0F;
    private static final float PEARL_EXPLOSION_BASE = 3.0F;
    private static final float PEARL_EXPLOSION_SPREAD = 5.0F;
    private static final float PEARL_EXPLOSION_SPREAD_RESEARCHED = 3.0F;

    public BlockNode(BlockBehaviour.Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(WATERLOGGED, false));
    }

    static BlockState replacing(BlockState replaced) {
        FluidState fluid = replaced.getFluidState();
        return TTBlocks.NODE.get().defaultBlockState().setValue(WATERLOGGED, fluid.isSourceOfType(Fluids.WATER));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(WATERLOGGED);
    }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    protected BlockState updateShape(
            BlockState state,
            Direction side,
            BlockState neighbor,
            LevelAccessor level,
            BlockPos pos,
            BlockPos neighborPos) {
        if (state.getValue(WATERLOGGED)) {
            level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }
        return super.updateShape(state, side, neighbor, level, pos, neighborPos);
    }

    @Override
    protected MapCodec<BlockNode> codec() {
        return CODEC;
    }

    @Override
    protected boolean canBeReplaced(BlockState state, Fluid fluid) {
        return false;
    }

    @Override
    public boolean canPlaceLiquid(
            @Nullable Player user, BlockGetter level, BlockPos pos, BlockState state, Fluid fluid) {
        return holdsWater(level, pos) && SimpleWaterloggedBlock.super.canPlaceLiquid(user, level, pos, state, fluid);
    }

    @Override
    public boolean placeLiquid(LevelAccessor level, BlockPos pos, BlockState state, FluidState fluid) {
        return holdsWater(level, pos) && SimpleWaterloggedBlock.super.placeLiquid(level, pos, state, fluid);
    }

    private static boolean holdsWater(BlockGetter level, BlockPos pos) {
        return !(level.getBlockEntity(pos) instanceof BlockEntityNode node) || node.getNodeType() != NodeType.HUNGRY;
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.INVISIBLE;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected VoxelShape getCollisionShape(
            BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.empty();
    }

    @Override
    public ItemStack getCloneItemStack(
            BlockState state, HitResult target, LevelReader level, BlockPos pos, Player player) {
        ItemStack stack = new ItemStack(TTItems.CREATIVE_NODE_PLACER.get());
        if (level instanceof Level world && level.getBlockEntity(pos) instanceof BlockEntityNode node) {
            node.saveToItem(stack, world.registryAccess());
        }
        return stack;
    }

    @Override
    protected ItemInteractionResult useItemOn(
            ItemStack stack,
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            InteractionHand hand,
            BlockHitResult hit) {
        ItemInteractionResult pearlResult = tryPrimordialPearl(stack, level, pos, player);
        return pearlResult != null ? pearlResult : super.useItemOn(stack, state, level, pos, player, hand, hit);
    }

    public static @Nullable ItemInteractionResult tryPrimordialPearl(
            ItemStack stack, Level level, BlockPos pos, Player player) {
        if (!stack.is(TTItems.PRIMORDIAL_PEARL.get())
                || stack.getDamageValue() > PrimordialPearlItem.PEARL_MAX_DAMAGE
                || !(level.getBlockEntity(pos) instanceof BlockEntityNode node)
                || node.isEnergized()) {
            return null;
        }
        if (!(level instanceof ServerLevel serverLevel)) {
            return ItemInteractionResult.SUCCESS;
        }

        boolean researched = PlayerResearchAccess.of(player).hasCompleted(TTIds.rl("primordial_nodes"));
        node.applyPrimordialPearl(serverLevel.random, researched);
        if (!player.getAbilities().instabuild) {
            stack.shrink(1);
        }

        AuraHelper.polluteAura(serverLevel, pos, PRIMORDIAL_PEARL_FLUX_POLLUTION, true);
        float strength = PEARL_EXPLOSION_BASE
                + serverLevel.random.nextFloat()
                        * (researched ? PEARL_EXPLOSION_SPREAD_RESEARCHED : PEARL_EXPLOSION_SPREAD);
        serverLevel.explode(
                null, pos.getX() + 0.5, pos.getY() + 1.5, pos.getZ() + 0.5, strength, Level.ExplosionInteraction.BLOCK);
        for (int i = 0; i < 33; i++) {
            BlockPos target = pos.offset(
                    serverLevel.random.nextInt(6) - serverLevel.random.nextInt(6),
                    serverLevel.random.nextInt(6) - serverLevel.random.nextInt(6),
                    serverLevel.random.nextInt(6) - serverLevel.random.nextInt(6));
            if (!serverLevel.isLoaded(target)
                    || !serverLevel.getBlockState(target).canBeReplaced()) {
                continue;
            }
            if (target.getY() < pos.getY()) {
                PhysicalFlux.placeGoo(serverLevel, target, PhysicalFlux.MAX_QUANTA);
            } else {
                PhysicalFlux.placeGas(serverLevel, target, PhysicalFlux.MAX_QUANTA);
            }
        }
        return ItemInteractionResult.SUCCESS;
    }

    public static void burstNode(Level level, BlockPos pos) {
        if (level instanceof ServerLevel serverLevel && level.getBlockEntity(pos) instanceof BlockEntityNode node) {
            node.burstIntoOrbs(serverLevel, pos);
        }
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new BlockEntityNode(pos, state);
    }

    @Override
    public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(
            Level level, BlockState state, BlockEntityType<T> type) {
        if (type != TTBlockEntities.NODE.get()) {
            return null;
        }
        if (level.isClientSide()) {
            return (tickLevel, pos, tickState, node) -> ((BlockEntityNode) node).clientTick(tickLevel, pos);
        }
        return (tickLevel, pos, tickState, node) -> ((BlockEntityNode) node).serverTick(tickLevel, pos);
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (level instanceof ServerLevel serverLevel && level.getBlockEntity(pos) instanceof BlockEntityNode node) {
            node.burstIntoOrbs(serverLevel, pos);
        }
        return super.playerWillDestroy(level, pos, state, player);
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
        unindexNode(state, level, pos, newState);
        super.onRemove(state, level, pos, newState, movedByPiston);
    }

    public static void unindexNode(BlockState state, Level level, BlockPos pos, BlockState newState) {
        if (level instanceof ServerLevel serverLevel && !state.is(newState.getBlock())) {
            NodeLocationIndex.get(serverLevel).remove(pos);
            TaintOrigins.unregister(serverLevel, pos);
            if (serverLevel.getBlockEntity(pos) instanceof BlockEntityNode node) {
                NodeBiomeSpread.revertPainted(serverLevel, pos, node.getNodeType());
            }
        }
    }
}
