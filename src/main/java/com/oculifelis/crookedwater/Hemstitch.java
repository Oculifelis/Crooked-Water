package com.oculifelis.crookedwater;

import net.minecraft.core.*;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.*;
import net.minecraft.world.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.*;

final class Hemstitch extends RiverMob {
    /** The silk line for the renderer: its anchor block, and 0 for no line or 1 + direction + 4 * reach. */
    private static final EntityDataAccessor<BlockPos> LINE_FROM = SynchedEntityData.defineId(Hemstitch.class, EntityDataSerializers.BLOCK_POS);
    private static final EntityDataAccessor<Integer> LINE = SynchedEntityData.defineId(Hemstitch.class, EntityDataSerializers.INT);
    private BlockPos anchor;
    private Direction across = Direction.EAST;
    private int reach = 4;
    private int timer;
    private boolean sheared;
    private int regrow;

    Hemstitch(EntityType<Hemstitch> type, Level level) { super(type, level); }

    @Override protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(LINE_FROM, BlockPos.ZERO);
        builder.define(LINE, 0);
    }

    /** The silk's two ends as the client knows them, or null while there is no silk. */
    Vec3[] silk() {
        int code = entityData.get(LINE);
        if (code == 0) return null;
        Direction dir = Direction.from2DDataValue((code - 1) & 3);
        Vec3 from = Vec3.atBottomCenterOf(entityData.get(LINE_FROM)).add(0, 0.88, 0);
        int span = (code - 1) >> 2;
        return new Vec3[] {from, from.add(dir.getStepX() * span, 0, dir.getStepZ() * span)};
    }

    private void syncLine() {
        if (anchor == null) return;
        entityData.set(LINE_FROM, anchor);
        entityData.set(LINE, sheared ? 0 : 1 + across.get2DDataValue() + 4 * reach);
    }

    boolean blocksRoute() { return anchor != null && !sheared && poseStage() != 2; }

    private Vec3 start() { return Vec3.atBottomCenterOf(anchor).add(0, 0.88, 0); }
    private Vec3 end() { return start().add(across.getStepX() * reach, 0, across.getStepZ() * reach); }

    boolean nearLine(Vec3 point, double radius) {
        if (anchor == null) return false;
        Vec3 span = end().subtract(start());
        double projection = Math.clamp(point.subtract(start()).dot(span) / span.lengthSqr(), 0, 1);
        return point.distanceToSqr(start().add(span.scale(projection))) < radius * radius;
    }

    @Override protected void customServerAiStep() {
        if (level().getDifficulty() == Difficulty.PEACEFUL) {
            if (poseStage() != 0) setStage(0);
            return;
        }
        if (anchor == null) {
            if (tickCount % 20 != 1) return;
            chooseLine();
            if (anchor == null) return;
        }
        if (regrow > 0 && --regrow == 0) sheared = false;
        syncLine();
        Vec3 middle = start().lerp(end(), 0.5);
        steer(middle.add(0, -0.22, 0), 0.15);
        if (distanceToSqr(middle) > 1.8) return;
        float facing = across.getClockWise().toYRot();
        setYRot(facing);
        setYBodyRot(facing);
        if (poseStage() == 1 && --timer <= 0) {
            strike();
            setStage(2);
            timer = 60;
        } else if (poseStage() == 2 && --timer <= 0) {
            setStage(0);
        } else if (poseStage() == 0 && !sheared && tickCount % 3 == 0) {
            AABB lane = new AABB(start(), end()).inflate(0.9, 0.75, 0.9);
            boolean crossed = !level().getEntities(this, lane, entity -> canTrigger(entity) && nearLine(entity.position(), 0.86)).isEmpty();
            if (crossed) {
                setStage(1);
                timer = 20;
            }
        }
        if (!sheared && tickCount % (poseStage() == 1 ? 3 : 14) == 0) {
            for (int i = 0; i <= reach * 2; i++) {
                particles(poseStage() == 1 ? ParticleTypes.CRIT : ParticleTypes.END_ROD,
                    start().lerp(end(), i / (2.0 * reach)), 1);
            }
        }
    }

    private void chooseLine() {
        for (BlockPos candidate : BlockPos.withinManhattan(blockPosition(), 7, 2, 7)) {
            if (!surface(candidate) || !dryGround(level(), candidate.below()) && !hasAdjacentBank(candidate)) continue;
            for (Direction dir : Direction.Plane.HORIZONTAL) {
                if (surface(candidate.relative(dir.getOpposite()))) continue;
                int width = 1;
                while (width < 7 && surface(candidate.relative(dir, width))) width++;
                if (width < 3 || width > 7 || !hasAdjacentBank(candidate.relative(dir, width - 1))) continue;
                anchor = candidate.immutable();
                across = dir;
                reach = width - 1;
                return;
            }
        }
    }

    private boolean surface(BlockPos p) { return level().hasChunkAt(p) && water(level(), p) && !water(level(), p.above()); }

    private boolean hasAdjacentBank(BlockPos p) {
        for (Direction dir : Direction.Plane.HORIZONTAL) {
            BlockPos side = p.relative(dir);
            if (dryGround(level(), side) || dryGround(level(), side.above())) return true;
        }
        return false;
    }

    private boolean canTrigger(Entity e) {
        return (e instanceof FishingHook && water(level(), BlockPos.containing(e.position().subtract(0, 0.24, 0))))
            || e instanceof Player player && player.isInWater() && !player.isSpectator() && !player.isCreative() && !player.isPassenger()
            || isVessel(e) && (water(level(), e.blockPosition()) || water(level(), e.blockPosition().below())) && Longwake.moving(e);
    }

    private void strike() {
        AABB lane = new AABB(start(), end()).inflate(1.2, 1, 1.2);
        for (Entity entity : level().getEntities(this, lane, e -> nearLine(e.position(), 1.22))) {
            Entity victim = isVessel(entity) ? entity.getFirstPassenger() : entity;
            if (victim instanceof Player player && !player.isSpectator() && !player.isCreative()
                && (isVessel(entity) || player.isInWater()) && player.hurt(damageSources().mobAttack(this), 4.0F)) {
                if (!player.isPassenger()) {
                    player.push(0, 0.34, 0);
                    player.hurtMarked = true;
                }
            }
        }
        particles(ParticleTypes.SPLASH, start().lerp(end(), 0.5), 16);
    }

    @Override protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);
        if (!held.is(Items.SHEARS) || poseStage() != 2 || sheared) return super.mobInteract(player, hand);
        if (!level().isClientSide) {
            sheared = true;
            regrow = 600;
            player.getInventory().placeItemBackInInventory(CrookedWater.stackOf(CrookedWater.SILK));
            held.hurtAndBreak(1, player, LivingEntity.getSlotForHand(hand));
        }
        return InteractionResult.sidedSuccess(level().isClientSide);
    }

    @Override public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (anchor != null) tag.putLong("Anchor", anchor.asLong());
        tag.putString("Across", across.getName());
        tag.putInt("Reach", reach);
        tag.putInt("Regrow", regrow);
    }

    @Override public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Anchor")) anchor = BlockPos.of(tag.getLong("Anchor"));
        Direction direction = Direction.byName(tag.getString("Across"));
        if (direction != null && direction.getAxis().isHorizontal()) across = direction;
        if (tag.contains("Reach")) reach = Math.clamp(tag.getInt("Reach"), 2, 6);
        regrow = Math.max(0, tag.getInt("Regrow"));
        sheared = regrow > 0;
    }
}
