package com.oculifelis.crookedwater;

import java.util.Comparator;
import java.util.function.Predicate;
import net.minecraft.core.*;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.network.syncher.*;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.*;

abstract class RiverMob extends PathfinderMob {
    private static final EntityDataAccessor<Integer> POSE = SynchedEntityData.defineId(RiverMob.class, EntityDataSerializers.INT);

    // client-side clip bookkeeping for the renderer; never saved or synced
    int animKey = -1;
    int animPrev = -1;
    float animAt;
    float animPrevAt;
    /** Client only: quarter turns the shelf cups have been given, so they stay turned after the turn clip. */
    int cupTurns;

    RiverMob(EntityType<? extends RiverMob> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(POSE, 0);
    }

    int poseStage() { return entityData.get(POSE); }
    void setStage(int pose) { entityData.set(POSE, pose); }

    @Override public boolean isPushedByFluid() { return false; }
    @Override public boolean isPushable() { return false; }
    @Override public boolean checkSpawnObstruction(LevelReader reader) { return reader.noCollision(this); }
    @Override public boolean removeWhenFarAway(double distance) { return !(this instanceof Punt || this instanceof Kilnmouth); }

    void steer(Vec3 target, double speed) {
        Vec3 delta = target.subtract(position());
        boolean wet = isInWater() || water(level(), blockPosition());
        double climb = wet ? Math.clamp(delta.y * 0.22, -0.13, 0.16) : getDeltaMovement().y;
        Vec3 horizontal = new Vec3(delta.x, 0, delta.z);
        if (horizontal.horizontalDistanceSqr() > 0.02) {
            float angle = (float) Math.toDegrees(Math.atan2(-delta.x, delta.z));
            setYRot(angle);
            setYBodyRot(angle);
            setYHeadRot(angle);
        }
        Vec3 step = horizontal.normalize().scale(Math.min(speed, horizontal.length()));
        if (!wet && delta.y > 0.45 && onGround() && horizontalCollision) climb = 0.36;
        setDeltaMovement(step.x, climb, step.z);
    }

    void hover(double y) {
        steer(new Vec3(getX(), y, getZ()), 0);
    }

    void particles(ParticleOptions kind, Vec3 at, int count) {
        if (level() instanceof ServerLevel server) server.sendParticles(kind, at.x, at.y, at.z, count, 0.16, 0.025, 0.16, 0.02);
    }

    Entity nearestWake(double reach, Predicate<Entity> extra) {
        return level().getEntities(this, getBoundingBox().inflate(reach),
            entity -> isWake(entity) && extra.test(entity)).stream()
            .min(Comparator.comparingDouble(this::distanceToSqr)).orElse(null);
    }

    static boolean isVessel(Entity entity) { return entity instanceof Boat || entity instanceof Punt; }

    static boolean isWake(Entity entity) {
        return isVessel(entity) || (entity instanceof net.minecraft.world.entity.player.Player && entity.isSwimming());
    }

    static boolean water(LevelReader level, BlockPos pos) {
        return level.getFluidState(pos).is(FluidTags.WATER);
    }

    static boolean dryGround(LevelReader level, BlockPos pos) {
        var ground = level.getBlockState(pos.below());
        return (ground.isFaceSturdy(level, pos.below(), Direction.UP) || ground.is(Blocks.MUD))
            && level.getBlockState(pos).getCollisionShape(level, pos).isEmpty()
            && level.getBlockState(pos.above()).getCollisionShape(level, pos.above()).isEmpty()
            && level.getFluidState(pos).isEmpty();
    }

    static BlockPos nearWater(LevelReader level, BlockPos pos) {
        for (Direction dir : Direction.Plane.HORIZONTAL) {
            for (int dy = 0; dy >= -1; dy--) {
                BlockPos next = pos.relative(dir).offset(0, dy, 0);
                if (water(level, next) && !water(level, next.above())) return next;
            }
        }
        return null;
    }

    static boolean bankSpawn(EntityType<?> type, ServerLevelAccessor level, BlockPos pos, int spacing) {
        if (!(level instanceof ServerLevel server)) return false;
        boolean shore = dryGround(level, pos) && nearWater(level, pos) != null;
        boolean shallows = water(level, pos) && !water(level, pos.above());
        if (!(shore || shallows && (CrookedWater.KILNMOUTH == null || type != CrookedWater.KILNMOUTH.get()))) return false;
        return server.getEntities(type, new AABB(pos).inflate(spacing, 4, spacing), entity -> true).isEmpty();
    }
}
