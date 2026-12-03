package com.oculifelis.crookedwater;

import java.util.Map;
import java.util.HashSet;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.core.*;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.phys.*;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

final class Longwake extends RiverMob {
    private static final Map<ServerLevel, Integer> RAIN_TICKS = new WeakHashMap<>();
    private Vec3 wake;
    private int follow;
    private int departure;
    private int sneeze;
    private int debris;
    private boolean parcel = true;
    private Long stretch;
    private Direction riverHeading;

    Longwake(EntityType<Longwake> type, Level level) { super(type, level); }

    static void trackRain(LevelTickEvent.Post event) {
        if (event.getLevel() instanceof ServerLevel level) {
            if (level.isRaining()) RAIN_TICKS.compute(level, (key, previous) -> previous == null ? 1 : Math.min(24000, previous + 1));
            else RAIN_TICKS.remove(level);
        }
    }

    static boolean canVisit(ServerLevelAccessor view, BlockPos pos) {
        if (!(view instanceof ServerLevel level) || RAIN_TICKS.getOrDefault(level, 0) < 1200 || !level.canSeeSky(pos.above())
            || !water(level, pos) || !water(level, pos.below()) || water(level, pos.above())) return false;
        return level.getEntities(CrookedWater.LONGWAKE.get(), new AABB(pos).inflate(90, 10, 90), entity -> true).isEmpty();
    }

    boolean hasParcel() { return poseStage() == 1 || poseStage() == 3; }

    @Override protected void customServerAiStep() {
        ServerLevel server = (ServerLevel) level();
        Recovery recovery = server.getDataStorage().computeIfAbsent(Recovery.FACTORY, "crooked_water_parcels");
        if (stretch == null) stretch = ChunkPos.asLong(getBlockX() >> 7, getBlockZ() >> 7);
        if (parcel && recovery.claimed.contains(stretch)) parcel = false;
        if (level().isRaining()) departure = 0;
        else if (++departure > 440 && !hasCustomName()) {
            discard();
            return;
        }
        if (sneeze > 0) sneeze--;
        setStage((parcel ? 1 : 0) + (sneeze > 0 ? 2 : 0));

        if (tickCount % 5 == 0) {
            Entity moving = nearestWake(16, e -> moving(e) && (e.isInWater() || water(level(), e.blockPosition().below())));
            if (moving != null) {
                wake = moving.position();
                follow = 70;
            }
            if (debris < 5) {
                for (ItemEntity item : level().getEntitiesOfClass(ItemEntity.class, getBoundingBox().inflate(0.45),
                    entity -> entity.isInWater() && (entity.getItem().is(Items.STICK) || entity.getItem().is(Items.KELP)))) {
                    item.getItem().shrink(1);
                    if (item.getItem().isEmpty()) item.discard();
                    debris++;
                    break;
                }
            }
        }

        BlockPos feet = blockPosition();
        BlockPos surface = water(level(), feet) ? feet : feet.below();
        if (follow > 0 && wake != null) {
            follow--;
            Vec3 direction = wake.subtract(position()).multiply(1, 0, 1);
            Vec3 heading = direction.normalize();
            BlockPos ahead = BlockPos.containing(position().add(heading.scale(1.7)));
            BlockPos landing = BlockPos.containing(wake.add(heading.scale(2.0)));
            boolean shoal = !water(level(), ahead) && !water(level(), ahead.below())
                || !water(level(), landing) && !water(level(), landing.below());
            if (shoal && direction.lengthSqr() < 20 && sneeze == 0 && (parcel || debris > 0)) {
                spit(wake, recovery);
                follow = 0;
            } else if (direction.lengthSqr() > 2.2) {
                steer(new Vec3(wake.x, surface.getY() + 0.7, wake.z), 0.12);
            } else hover(surface.getY() + 0.7);
        } else if (isInWater()) {
            cruise(surface);
        }
        if (tickCount % 12 == 0 && follow > 0) particles(ParticleTypes.SPLASH, position().add(0, 0.3, 0), 5);
    }

    private void cruise(BlockPos surface) {
        if (riverHeading == null || tickCount % 20 == 0 || !water(level(), surface.relative(riverHeading, 2))) {
            Direction preferred = riverHeading == null ? getDirection() : riverHeading;
            int best = -1;
            for (Direction bearing : Direction.Plane.HORIZONTAL) {
                int distance = 0;
                for (int i = 1; i <= 12; i++) {
                    BlockPos next = surface.relative(bearing, i);
                    if (!level().hasChunkAt(next) || !water(level(), next)) break;
                    distance++;
                }
                int score = distance * 3 + (bearing == preferred ? 2 : bearing == preferred.getOpposite() ? 0 : 1);
                if (score > best) {
                    best = score;
                    riverHeading = bearing;
                }
            }
        }
        Vec3 target = position().add(riverHeading.getStepX() * 3, 0, riverHeading.getStepZ() * 3);
        if (water(level(), surface.relative(riverHeading, 2))) {
            steer(new Vec3(target.x, surface.getY() + 0.68, target.z), departure > 0 ? 0.10 : 0.045);
        } else hover(surface.getY() + 0.68);
    }

    // A boat rowed by a player moves through client packets: on the server its motion reads zero and its old
    // position may already match, so the position is also compared against a sample taken a few ticks earlier.
    private static final Map<Entity, Trail> TRAILS = new WeakHashMap<>();

    private record Trail(Vec3 position, long time, boolean moved) {}

    static boolean moving(Entity e) {
        if (e.getDeltaMovement().horizontalDistanceSqr() > 0.0025
            || Math.pow(e.getX() - e.xo, 2) + Math.pow(e.getZ() - e.zo, 2) > 0.0025) return true;
        if (e.level().isClientSide) return false;
        long now = e.level().getGameTime();
        Trail trail = TRAILS.get(e);
        if (trail == null || now - trail.time() > 40 || now < trail.time()) {
            TRAILS.put(e, new Trail(e.position(), now, false));
            return false;
        }
        if (now - trail.time() < 4) return trail.moved();
        boolean moved = e.position().subtract(trail.position()).horizontalDistanceSqr() > 0.0025 * (now - trail.time());
        TRAILS.put(e, new Trail(e.position(), now, moved));
        return moved;
    }

    private void spit(Vec3 toward, Recovery recovery) {
        sneeze = 24;
        Vec3 aim = toward.subtract(position()).normalize();
        if (parcel) {
            ItemEntity drop = spawnAtLocation(new ItemStack(CrookedWater.PARCEL.get()), 0.65F);
            if (drop != null) {
                drop.setDeltaMovement(aim.scale(0.25).add(0, 0.24, 0));
                recovery.claimed.add(stretch);
                recovery.setDirty();
                parcel = false;
            }
        }
        if (debris > 0) {
            ItemEntity sticks = spawnAtLocation(new ItemStack(Items.STICK, debris), 0.65F);
            if (sticks != null) {
                sticks.setDeltaMovement(aim.scale(0.22).add(0, 0.16, 0));
                debris = 0;
            }
        }
        particles(ParticleTypes.SPLASH, position().add(0, 0.8, 0), 28);
    }

    @Override public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Parcel", parcel);
        tag.putInt("Debris", debris);
        tag.putInt("Departure", departure);
        if (stretch != null) tag.putLong("Stretch", stretch);
    }

    @Override public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Parcel")) parcel = tag.getBoolean("Parcel");
        debris = Math.clamp(tag.getInt("Debris"), 0, 5);
        departure = Math.clamp(tag.getInt("Departure"), 0, 440);
        if (tag.contains("Stretch")) stretch = tag.getLong("Stretch");
    }

    private static final class Recovery extends SavedData {
        static final Factory<Recovery> FACTORY = new Factory<>(Recovery::new, (tag, registries) -> {
            Recovery saved = new Recovery();
            for (long stretch : tag.getLongArray("Claimed")) saved.claimed.add(stretch);
            return saved;
        });
        final Set<Long> claimed = new HashSet<>();

        @Override public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
            tag.putLongArray("Claimed", claimed.stream().mapToLong(Long::longValue).sorted().toArray());
            return tag;
        }
    }
}
