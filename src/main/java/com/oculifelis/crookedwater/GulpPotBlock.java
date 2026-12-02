package com.oculifelis.crookedwater;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.*;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.*;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.level.material.*;
import net.minecraft.world.phys.*;
import net.minecraft.world.phys.shapes.*;
import net.neoforged.neoforge.common.util.TriState;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

final class GulpPotBlock extends BaseEntityBlock implements SimpleWaterloggedBlock {
    static final MapCodec<GulpPotBlock> CODEC = simpleCodec(GulpPotBlock::new);
    static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
    static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    private static final VoxelShape POT_SHAPE = Block.box(2, 0, 2, 14, 13, 14);

    GulpPotBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(WATERLOGGED, false));
    }

    @Override protected MapCodec<GulpPotBlock> codec() { return CODEC; }
    @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) { return new Pot(pos, state); }
    @Override protected RenderShape getRenderShape(BlockState state) { return RenderShape.MODEL; }

    static void allowFilterSample(PlayerInteractEvent.RightClickBlock event) {
        if (event.getEntity().isSecondaryUseActive() && event.getUseBlock().isDefault()
            && event.getLevel().getBlockState(event.getPos()).is(CrookedWater.GULP_POT.get())) {
            event.setUseBlock(TriState.TRUE);
        }
    }
    @Override protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) { return POT_SHAPE; }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, WATERLOGGED);
    }

    @Override public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return defaultBlockState().setValue(FACING, ctx.getHorizontalDirection().getOpposite())
            .setValue(WATERLOGGED, ctx.getLevel().getFluidState(ctx.getClickedPos()).is(FluidTags.WATER));
    }

    @Override protected FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override protected BlockState updateShape(BlockState state, Direction direction, BlockState neighbor, LevelAccessor level,
        BlockPos pos, BlockPos neighborPos) {
        if (state.getValue(WATERLOGGED)) level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        return super.updateShape(state, direction, neighbor, level, pos, neighborPos);
    }

    @Override protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState replaced, boolean moved) {
        super.onPlace(state, level, pos, replaced, moved);
        if (!level.isClientSide && !replaced.is(this)) level.scheduleTick(pos, this, 8);
    }

    @Override protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (level.getBlockEntity(pos) instanceof Pot pot && pot.isEmpty()) {
            BlockPos mouth = pos.relative(state.getValue(FACING));
            for (ItemEntity entity : level.getEntitiesOfClass(ItemEntity.class, new AABB(mouth).inflate(0.12, 0.22, 0.12),
                item -> item.isInWater() && pot.matches(item.getItem()))) {
                pot.setItem(0, entity.getItem().split(1));
                if (entity.getItem().isEmpty()) entity.discard();
                break;
            }
        }
        level.scheduleTick(pos, this, 8);
    }

    @Override protected ItemInteractionResult useItemOn(ItemStack held, BlockState state, Level level, BlockPos pos,
        Player player, InteractionHand hand, BlockHitResult hit) {
        if (!(level.getBlockEntity(pos) instanceof Pot pot)) return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        if (held.getItem() instanceof DyeItem dye && !player.isShiftKeyDown()) {
            if (!level.isClientSide && pot.glaze != dye.getDyeColor().getId()) {
                pot.glaze = dye.getDyeColor().getId();
                held.consume(1, player);
                pot.setChanged();
            }
            return ItemInteractionResult.sidedSuccess(level.isClientSide);
        }
        if (player.isShiftKeyDown()) {
            if (!level.isClientSide) {
                pot.filter = held.copyWithCount(1);
                pot.setChanged();
                player.displayClientMessage(pot.filter.isEmpty()
                    ? net.minecraft.network.chat.Component.translatable("crooked_water.pot.clear")
                    : net.minecraft.network.chat.Component.translatable("crooked_water.pot.filter", held.getHoverName()), true);
            }
            return ItemInteractionResult.sidedSuccess(level.isClientSide);
        }
        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    @Override protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!(level.getBlockEntity(pos) instanceof Pot pot)) return InteractionResult.PASS;
        if (!level.isClientSide) {
            if (player.isShiftKeyDown()) {
                pot.filter = ItemStack.EMPTY;
                pot.setChanged();
            } else if (!pot.isEmpty()) player.getInventory().placeItemBackInInventory(pot.removeItem(0, 1));
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState replaced, boolean moved) {
        if (!state.is(replaced.getBlock()) && !level.isClientSide && level.getBlockEntity(pos) instanceof Pot pot) {
            Containers.dropContents(level, pos, pot);
        }
        super.onRemove(state, level, pos, replaced, moved);
    }

    static final class Pot extends BlockEntity implements WorldlyContainer {
        private static final int[] SLOTS = {0};
        ItemStack contents = ItemStack.EMPTY;
        ItemStack filter = ItemStack.EMPTY;
        int glaze = -1;

        Pot(BlockPos pos, BlockState state) { super(CrookedWater.POT.get(), pos, state); }
        boolean matches(ItemStack stack) { return filter.isEmpty() || ItemStack.isSameItemSameComponents(filter, stack); }
        @Override public int getContainerSize() { return 1; }
        @Override public int getMaxStackSize() { return 1; }
        @Override public boolean isEmpty() { return contents.isEmpty(); }
        @Override public ItemStack getItem(int slot) { return slot == 0 ? contents : ItemStack.EMPTY; }
        @Override public void setItem(int slot, ItemStack stack) { if (slot == 0) { contents = stack.copyWithCount(1); setChanged(); } }
        @Override public ItemStack removeItem(int slot, int amount) { return amount > 0 ? removeItemNoUpdate(slot) : ItemStack.EMPTY; }
        @Override public ItemStack removeItemNoUpdate(int slot) {
            if (slot != 0 || contents.isEmpty()) return ItemStack.EMPTY;
            ItemStack removed = contents;
            clearContent();
            return removed;
        }
        @Override public void clearContent() { contents = ItemStack.EMPTY; setChanged(); }
        @Override public boolean stillValid(Player player) { return Container.stillValidBlockEntity(this, player); }
        @Override public int[] getSlotsForFace(Direction side) { return SLOTS; }
        @Override public boolean canPlaceItemThroughFace(int slot, ItemStack stack, Direction side) { return false; }
        @Override public boolean canTakeItemThroughFace(int slot, ItemStack stack, Direction side) { return true; }

        @Override public void setChanged() {
            super.setChanged();
            if (level != null && !level.isClientSide) level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
        }

        @Override protected void saveAdditional(CompoundTag tag, HolderLookup.Provider lookup) {
            super.saveAdditional(tag, lookup);
            if (!contents.isEmpty()) tag.put("Contents", contents.save(lookup));
            if (!filter.isEmpty()) tag.put("Filter", filter.save(lookup));
            tag.putInt("Glaze", glaze);
        }

        @Override protected void loadAdditional(CompoundTag tag, HolderLookup.Provider lookup) {
            super.loadAdditional(tag, lookup);
            contents = ItemStack.parseOptional(lookup, tag.getCompound("Contents"));
            filter = ItemStack.parseOptional(lookup, tag.getCompound("Filter"));
            glaze = tag.contains("Glaze") ? tag.getInt("Glaze") : -1;
        }

        @Override public CompoundTag getUpdateTag(HolderLookup.Provider lookup) { return saveWithoutMetadata(lookup); }
        @Override public ClientboundBlockEntityDataPacket getUpdatePacket() { return ClientboundBlockEntityDataPacket.create(this); }

        /** A new glaze changes the block tint, so the chunk has to be drawn again on the client. */
        @Override public void onDataPacket(net.minecraft.network.Connection net, ClientboundBlockEntityDataPacket packet,
                                           HolderLookup.Provider lookup) {
            int before = glaze;
            super.onDataPacket(net, packet, lookup);
            if (level != null && glaze != before) level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_IMMEDIATE);
        }
    }
}
