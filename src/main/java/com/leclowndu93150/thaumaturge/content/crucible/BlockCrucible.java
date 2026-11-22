package com.leclowndu93150.thaumaturge.content.crucible;

import com.leclowndu93150.thaumaturge.content.entity.EntitySpecialItem;
import com.leclowndu93150.thaumaturge.registry.TTBlockEntities;
import com.mojang.serialization.MapCodec;
import java.util.List;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.InsideBlockEffectType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.transfer.fluid.FluidUtil;
import org.jspecify.annotations.Nullable;

public class BlockCrucible extends BaseEntityBlock {
    private static final double[][] SHAPE_BOXES = {{0.0, 0.1875, 0.0, 0.125, 1.0, 1.0}, {0.125, 0.1875, 0.125, 0.875, 0.19, 0.875}, {0.875, 0.1875, 0.0, 1.0, 1.0, 1.0},
            {0.125, 0.1875, 0.0, 0.875, 1.0, 0.125}, {0.125, 0.1875, 0.875, 0.875, 1.0, 1.0}, {0.0, 0.0, 0.0, 0.1875, 0.1875, 0.125}, {0.0, 0.0, 0.125, 0.125, 0.1875, 0.1875},
            {0.8125, 0.0, 0.0, 1.0, 0.1875, 0.125}, {0.875, 0.0, 0.125, 1.0, 0.1875, 0.1875}, {0.0, 0.0, 0.875, 0.1875, 0.1875, 1.0}, {0.0, 0.0, 0.8125, 0.125, 0.1875, 0.875},
            {0.8125, 0.0, 0.875, 1.0, 0.1875, 1.0}, {0.875, 0.0, 0.8125, 1.0, 0.1875, 0.875}};

    public static final MapCodec<BlockCrucible> CODEC = simpleCodec(BlockCrucible::new);
    public static final VoxelShape SHAPE = buildShape();

    private static final List<InsideBlockEffectType> CONTACT_EFFECTS = List.of(InsideBlockEffectType.EXTINGUISH, InsideBlockEffectType.CLEAR_FREEZE);
    private static final int TANK_SLOT = 0;
    private static final int ANALOG_STEPS = 14;
    private static final int MAX_SIGNAL = 15;
    private static final int CONTACT_INTERVAL = 10;
    private static final float CONTACT_VOLUME = 0.4F;
    private static final float CONTACT_PITCH_BASE = 2.0F;
    private static final float CONTACT_PITCH_SPREAD = 0.4F;

    public BlockCrucible(Properties properties) {
        super(properties);
    }

    private static VoxelShape buildShape() {
        VoxelShape shape = Shapes.empty();
        for (double[] box : SHAPE_BOXES) {
            shape = Shapes.or(shape, Shapes.box(box[0], box[1], box[2], box[3], box[4], box[5]));
        }
        return shape;
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new BlockEntityCrucible(pos, state);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return getShape(state, level, pos, context);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        BlockEntityCrucible crucible = crucibleAt(level, pos);
        if (crucible == null) {
            return InteractionResult.PASS;
        }
        if (level.isClientSide()) {
            boolean expected = isWaterFill(stack) ? hasRoom(crucible) : dropAllowed(crucible, player, hit);
            return expected ? InteractionResult.SUCCESS : InteractionResult.TRY_WITH_EMPTY_HAND;
        }
        boolean handled = isWaterFill(stack) ? tryFill(pos, crucible, hand, player) : tryDropIn(crucible, stack, player, hit);
        return handled ? InteractionResult.SUCCESS_SERVER : InteractionResult.TRY_WITH_EMPTY_HAND;
    }

    private static boolean tryDropIn(BlockEntityCrucible crucible, ItemStack stack, Player player, BlockHitResult hit) {
        if (!dropAllowed(crucible, player, hit) || crucible.dropIn(stack.copyWithCount(1), player) != null) {
            return false;
        }
        stack.shrink(1);
        return true;
    }

    private static boolean dropAllowed(BlockEntityCrucible crucible, Player player, BlockHitResult hit) {
        return hit.getDirection() == Direction.UP && !player.isShiftKeyDown() && crucible.isBoiling();
    }

    private static boolean tryFill(BlockPos pos, BlockEntityCrucible crucible, InteractionHand hand, Player player) {
        return hasRoom(crucible) && FluidUtil.interactWithFluidHandler(player, hand, pos, crucible.getTank());
    }

    private static boolean hasRoom(BlockEntityCrucible crucible) {
        return crucible.getTank().getAmountAsInt(TANK_SLOT) < BlockEntityCrucible.TANK_CAPACITY;
    }

    private static boolean isWaterFill(ItemStack stack) {
        FluidStack contained = FluidUtil.getFirstStackContained(stack);
        boolean fullBucket = contained.getAmount() >= FluidType.BUCKET_VOLUME;
        return fullBucket && contained.getFluid() == Fluids.WATER;
    }

    private static @Nullable BlockEntityCrucible crucibleAt(BlockGetter level, BlockPos pos) {
        return level.getBlockEntity(pos, TTBlockEntities.CRUCIBLE.get()).orElse(null);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!player.isShiftKeyDown()) {
            return InteractionResult.PASS;
        }
        return level.isClientSide() ? InteractionResult.SUCCESS : emptyCrucible(level, pos);
    }

    private static InteractionResult emptyCrucible(Level level, BlockPos pos) {
        Optional.ofNullable(crucibleAt(level, pos)).ifPresent(BlockEntityCrucible::emptyOut);
        return InteractionResult.SUCCESS_SERVER;
    }

    @Override
    protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity, InsideBlockEffectApplier effectApplier, boolean intersects) {
        if (level instanceof ServerLevel serverLevel) {
            Optional.ofNullable(crucibleAt(serverLevel, pos)).filter(BlockEntityCrucible::isBoiling).ifPresent(crucible -> applyContact(serverLevel, pos, entity, effectApplier, crucible));
        }
        super.entityInside(state, level, pos, entity, effectApplier, intersects);
    }

    private static void applyContact(ServerLevel level, BlockPos pos, Entity entity, InsideBlockEffectApplier effectApplier, BlockEntityCrucible crucible) {
        if (entity instanceof ItemEntity itemEntity && !(entity instanceof EntitySpecialItem)) {
            crucible.absorbThrown(itemEntity);
        } else if (entity instanceof LivingEntity living && entity.tickCount % CONTACT_INTERVAL == 0) {
            scald(level, pos, living, effectApplier);
        }
    }

    private static void scald(ServerLevel level, BlockPos pos, LivingEntity living, InsideBlockEffectApplier effectApplier) {
        if (living.isInvulnerableTo(level, level.damageSources().lava())) {
            return;
        }
        living.lavaHurt();
        CONTACT_EFFECTS.forEach(effectApplier::apply);
        Vec3 center = Vec3.atCenterOf(pos);
        float pitch = CONTACT_PITCH_BASE + level.getRandom().nextFloat() * CONTACT_PITCH_SPREAD;
        level.playSound(null, center.x, center.y, center.z, SoundEvents.LAVA_EXTINGUISH, SoundSource.BLOCKS, CONTACT_VOLUME, pitch);
    }

    @Override
    public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return createTickerHelper(type, TTBlockEntities.CRUCIBLE.get(), BlockEntityCrucible::staticTick);
    }

    @Override
    protected boolean hasAnalogOutputSignal(BlockState state) {
        return true;
    }

    @Override
    protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos, Direction direction) {
        BlockEntityCrucible crucible = crucibleAt(level, pos);
        int total = crucible == null ? 0 : crucible.getAspects().totalAmount();
        if (total <= 0) {
            return 0;
        }
        return Math.min(MAX_SIGNAL, Mth.floor((float) total / BlockEntityCrucible.MAX_ASPECT * ANALOG_STEPS) + 1);
    }
}
