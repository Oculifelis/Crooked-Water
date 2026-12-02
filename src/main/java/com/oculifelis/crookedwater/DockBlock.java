package com.oculifelis.crookedwater;

import com.mojang.serialization.MapCodec;
import java.util.Comparator;
import net.minecraft.core.*;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.*;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.phys.*;
import net.minecraft.world.phys.shapes.*;

final class DockBlock extends BaseEntityBlock {
    static final MapCodec<DockBlock> CODEC = simpleCodec(DockBlock::new);
    static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
    static final BooleanProperty POWERED = BlockStateProperties.POWERED;
    private static final VoxelShape POST_SHAPE = Block.box(4, 0, 4, 12, 16, 12);

    DockBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(POWERED, false));
    }

    @Override protected MapCodec<DockBlock> codec() { return CODEC; }
    @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) { return new Post(pos, state); }
    @Override protected RenderShape getRenderShape(BlockState state) { return RenderShape.MODEL; }
    @Override protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) { return POST_SHAPE; }
    @Override protected boolean isSignalSource(BlockState state) { return true; }
    @Override protected int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction dir) {
        return state.getValue(POWERED) ? 15 : 0;
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, POWERED);
    }

    @Override public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return defaultBlockState().setValue(FACING, ctx.getHorizontalDirection());
    }

    @Override protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState previous, boolean moving) {
        super.onPlace(state, level, pos, previous, moving);
        if (!level.isClientSide && !previous.is(this)) level.scheduleTick(pos, this, 1);
    }

    @Override protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
        Player player, InteractionHand hand, BlockHitResult hit) {
        if (!state.is(CrookedWater.SLIP_POST.get())) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        if (!(stack.is(Items.FISHING_ROD) || stack.is(CrookedWater.SILK.get()) || stack.is(Items.SHEARS))) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        if (level instanceof ServerLevel server && level.getBlockEntity(pos) instanceof Post receiver) {
            if (stack.is(Items.FISHING_ROD)) {
                boolean called = server.getEntitiesOfClass(Punt.class, new AABB(pos).inflate(34)).stream()
                    .sorted(Comparator.comparingDouble(punt -> punt.distanceToSqr(Vec3.atCenterOf(pos))))
                    .anyMatch(punt -> punt.call(player, pos));
                if (!called) tell(player, "no_punt");
            } else if (stack.is(Items.SHEARS) && receiver.partner != null) {
                receiver.partner = null;
                receiver.setChanged();
                if (state.getValue(POWERED)) power(server, pos, state, false);
                popResource(level, pos, new ItemStack(CrookedWater.SILK.get()));
                stack.hurtAndBreak(1, player, net.minecraft.world.entity.LivingEntity.getSlotForHand(hand));
            } else if (stack.is(CrookedWater.SILK.get())) {
                attachSilk(stack, server, pos, player, receiver);
            }
        }
        return ItemInteractionResult.sidedSuccess(level.isClientSide);
    }

    private void attachSilk(ItemStack stack, ServerLevel level, BlockPos pos, Player player, Post receiver) {
        CustomData selection = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY);
        CompoundTag selected = selection.copyTag();
        BlockPos first = selected.contains("SilkFrom") ? BlockPos.of(selected.getLong("SilkFrom")) : null;
        if (first == null || first.equals(pos) || !selected.getString("SilkDimension").equals(level.dimension().location().toString())
            || !level.hasChunkAt(first) || !level.getBlockState(first).is(CrookedWater.SLIP_POST.get())) {
            CustomData.update(DataComponents.CUSTOM_DATA, stack, data -> {
                data.putLong("SilkFrom", pos.asLong());
                data.putString("SilkDimension", level.dimension().location().toString());
            });
            tell(player, "silk_selected");
            return;
        }
        int dx = pos.getX() - first.getX();
        int dz = pos.getZ() - first.getZ();
        int length = Math.abs(dx) + Math.abs(dz);
        if (pos.getY() != first.getY() || dx != 0 && dz != 0 || length < 2 || length > 6 || receiver.partner != null) {
            tell(player, "silk_alignment");
            return;
        }
        Direction axis = Direction.getNearest(dx, 0, dz);
        for (int i = 1; i < length; i++) {
            BlockPos span = first.relative(axis, i);
            if (!level.getBlockState(span).getCollisionShape(level, span).isEmpty()) {
                tell(player, "silk_blocked");
                return;
            }
        }
        receiver.partner = first;
        receiver.setChanged();
        stack.remove(DataComponents.CUSTOM_DATA);
        stack.consume(1, player);
        level.scheduleTick(pos, this, 1);
        tell(player, "silk_linked");
    }

    private static void tell(Player player, String key) {
        player.displayClientMessage(Component.translatable("crooked_water.dock." + key), true);
    }

    @Override protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource rng) {
        if (!(level.getBlockEntity(pos) instanceof Post post)) return;
        if (state.is(CrookedWater.WAKE_VANE.get())) {
            updateVane(state, level, pos);
            level.scheduleTick(pos, this, 6);
            return;
        }
        if (post.partner == null) return;
        if (!level.hasChunkAt(post.partner)) {
            level.scheduleTick(pos, this, 20);
            return;
        }
        if (!level.getBlockState(post.partner).is(CrookedWater.SLIP_POST.get())) {
            post.partner = null;
            post.setChanged();
            power(level, pos, state, false);
            popResource(level, pos, new ItemStack(CrookedWater.SILK.get()));
            return;
        }
        Vec3 start = Vec3.atCenterOf(pos);
        Vec3 end = Vec3.atCenterOf(post.partner);
        Vec3 left = start.lerp(end, 0.10).add(0, -0.25, 0);
        Vec3 right = start.lerp(end, 0.90).add(0, -0.25, 0);
        AABB line = new AABB(left, right).inflate(0.15, 1.2, 0.15);
        boolean crossed = !level.getEntities((Entity) null, line, RiverMob::isVessel).isEmpty();
        if (crossed && !post.occupied) post.pulseUntil = level.getGameTime() + 10;
        post.occupied = crossed;
        power(level, pos, state, level.getGameTime() < post.pulseUntil);
        if (level.getGameTime() % 20 < 2) {
            int points = (int) start.distanceTo(end) * 3;
            for (int i = 1; i < points; i++) {
                Vec3 at = left.lerp(right, i / (double) points);
                level.sendParticles(ParticleTypes.WAX_ON, at.x, at.y, at.z, 1, 0, 0, 0, 0);
            }
        }
        level.scheduleTick(pos, this, 2);
    }

    private static void updateVane(BlockState state, ServerLevel level, BlockPos pos) {
        Vec3 center = Vec3.atCenterOf(pos);
        level.getEntities((Entity) null, new AABB(pos).inflate(7, 2, 7),
            e -> RiverMob.isWake(e) && Longwake.moving(e) && (e.isInWater() || RiverMob.water(level, e.blockPosition().below())))
            .stream().min(Comparator.comparingDouble(e -> e.distanceToSqr(center))).ifPresent(wake -> {
                Vec3 offset = wake.position().subtract(center);
                Direction facing = Direction.getNearest(offset.x, 0, offset.z);
                if (facing != state.getValue(FACING)) level.setBlock(pos, state.setValue(FACING, facing), UPDATE_CLIENTS);
            });
    }

    private void power(Level level, BlockPos pos, BlockState state, boolean powered) {
        if (state.getValue(POWERED) == powered) return;
        level.setBlock(pos, state.setValue(POWERED, powered), UPDATE_ALL);
        level.updateNeighborsAt(pos.below(), this);
    }

    @Override protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState replaced, boolean moved) {
        if (!state.is(replaced.getBlock()) && !level.isClientSide && level.getBlockEntity(pos) instanceof Post post
            && post.partner != null) popResource(level, pos, new ItemStack(CrookedWater.SILK.get()));
        super.onRemove(state, level, pos, replaced, moved);
    }

    static final class Post extends BlockEntity {
        BlockPos partner;
        boolean occupied;
        long pulseUntil;

        Post(BlockPos pos, BlockState state) { super(CrookedWater.POST.get(), pos, state); }

        @Override protected void saveAdditional(CompoundTag tag, HolderLookup.Provider lookup) {
            super.saveAdditional(tag, lookup);
            if (partner != null) tag.putLong("Partner", partner.asLong());
            tag.putLong("PulseUntil", pulseUntil);
            tag.putBoolean("Occupied", occupied);
        }

        @Override protected void loadAdditional(CompoundTag tag, HolderLookup.Provider lookup) {
            super.loadAdditional(tag, lookup);
            partner = tag.contains("Partner") ? BlockPos.of(tag.getLong("Partner")) : null;
            occupied = tag.getBoolean("Occupied");
            pulseUntil = tag.getLong("PulseUntil");
        }

        /** The client draws the silk, so it needs to know the partner post. */
        @Override public CompoundTag getUpdateTag(HolderLookup.Provider lookup) {
            CompoundTag tag = super.getUpdateTag(lookup);
            if (partner != null) tag.putLong("Partner", partner.asLong());
            return tag;
        }

        @Override public net.minecraft.network.protocol.Packet<net.minecraft.network.protocol.game.ClientGamePacketListener> getUpdatePacket() {
            return net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket.create(this);
        }

        @Override public void setChanged() {
            super.setChanged();
            if (level != null && !level.isClientSide) level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
        }
    }
}
