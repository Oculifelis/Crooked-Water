package com.oculifelis.crookedwater;

import java.util.*;
import net.minecraft.core.*;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.*;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

final class Punt extends RiverMob {
    private static final EntityDataAccessor<Integer> SHELL = SynchedEntityData.defineId(Punt.class, EntityDataSerializers.INT);
    private static final int MAX_ROUTE = 32;
    private BlockPos home;
    private BlockPos far;
    private BlockPos destination;
    private BlockPos offeredStop;
    private boolean wild = true;
    private boolean discovered;
    private int wait;
    private List<BlockPos> route = List.of();
    private int nextStep;
    private int stuck;
    private int retries;
    private UUID paidBy;

    Punt(EntityType<Punt> type, Level level) { super(type, level); }

    @Override protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(SHELL, Boat.Type.OAK.ordinal());
    }

    int shell() { return entityData.get(SHELL); }
    boolean ready() { return poseStage() != 0; }

    @Override protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);
        Boat.Type wood = CrookedWater.boatType(held.getItem());
        boolean clay = held.is(Items.CLAY_BALL);
        boolean cut = held.is(Items.SHEARS);
        boolean boarding = held.isEmpty() && ready();
        if (!(wood != null && shell() < 0 || clay && shell() >= 0 || cut && shell() >= 0 || boarding)) {
            return super.mobInteract(player, hand);
        }
        if (!(level() instanceof ServerLevel)) return InteractionResult.SUCCESS;

        if (wood != null && shell() < 0 && destination == null) {
            BlockPos post = BlockPos.findClosestMatch(blockPosition(), 4, 2,
                p -> level().getBlockState(p).is(CrookedWater.SLIP_POST.get())).orElse(null);
            if (post == null || landing(post) == null) return message(player, "offer_at_post");
            entityData.set(SHELL, wood.ordinal());
            held.consume(1, player);
            wild = false;
            home = post;
            far = null;
            setPersistenceRequired();
            return message(player, "link");
        }
        if (cut && shell() >= 0 && !isVehicle() && destination == null) {
            spawnAtLocation(CrookedWater.boatItem(Boat.Type.byId(shell())));
            held.hurtAndBreak(1, player, LivingEntity.getSlotForHand(hand));
            entityData.set(SHELL, -1);
            clearRoute();
            return InteractionResult.CONSUME;
        }
        if (clay && shell() >= 0 && destination == null && paidBy == null && home != null && far != null) {
            BlockPos from = nearestStop();
            BlockPos to = from.equals(home) ? far : home;
            if (target(from).distanceToSqr(position()) > 6.25) return message(player, "wait_at_post");
            if (findRoute(to).isEmpty()) return message(player, "blocked");
            paidBy = player.getUUID();
            offeredStop = to;
            wait = 240;
            held.consume(1, player);
            setStage(1);
            return message(player, "board");
        }
        if (held.isEmpty() && player.getUUID().equals(paidBy) && !isVehicle() && offeredStop != null && player.startRiding(this)) {
            if (!startTrip(offeredStop)) ejectPassengers();
            else {
                paidBy = null;
                offeredStop = null;
                setStage(2);
            }
            return InteractionResult.CONSUME;
        }
        return InteractionResult.PASS;
    }

    private InteractionResult message(Player player, String key) {
        player.displayClientMessage(Component.translatable("crooked_water.punt." + key), true);
        return InteractionResult.CONSUME;
    }

    boolean call(Player player, BlockPos post) {
        if (wild || shell() < 0 || home == null || destination != null || paidBy != null || isVehicle()) return false;
        if (far == null && !post.equals(home) && home.distSqr(post) <= MAX_ROUTE * MAX_ROUTE && landing(post) != null) {
            if (!startTrip(post)) {
                message(player, "blocked");
                return true;
            }
            far = post.immutable();
            message(player, "linked");
            return true;
        }
        if (post.equals(home) || post.equals(far)) {
            if (!startTrip(post)) message(player, "blocked");
            return true;
        }
        return false;
    }

    @Override protected void customServerAiStep() {
        if (!discovered && wild) {
            discovered = true;
            BlockPos bank = BlockPos.findClosestMatch(blockPosition(), 7, 2,
                p -> dryGround(level(), p) && nearWater(level(), p) != null).orElse(null);
            if (bank != null) {
                BlockPos firstWater = nearWater(level(), bank);
                for (Direction dir : Direction.Plane.HORIZONTAL) {
                    BlockPos next = firstWater;
                    int width = 0;
                    while (width < 24 && water(level(), next)) {
                        width++;
                        next = next.relative(dir);
                    }
                    if (width < 4 || width == 24) continue;
                    BlockPos opposite = dryGround(level(), next) ? next : next.above();
                    if (!dryGround(level(), opposite)) continue;
                    home = bank;
                    far = opposite;
                    if (startTrip(home)) break;
                    clearRoute();
                }
            }
        }
        if (!wild && (missingPost(home) || missingPost(far))) {
            ejectPassengers();
            clearRoute();
        }
        if (wait > 0 && --wait == 0 && paidBy != null) {
            spawnAtLocation(Items.CLAY_BALL);
            paidBy = null;
            offeredStop = null;
            setStage(0);
        }
        if (destination != null) {
            travelRoute();
        } else if (wild && home != null && far != null && wait == 0) {
            if (tickCount % 30 == 0) startTrip(nearestStop().equals(home) ? far : home);
        } else if (isInWater()) {
            // ride at the surface, shell or no shell: walk up to the top water block
            BlockPos top = blockPosition();
            for (int i = 0; i < 8 && water(level(), top.above()); i++) top = top.above();
            hover(top.getY() + (shell() < 0 ? 0.76 : 0.72));
        }
        if (tickCount % 8 == 0 && isInWater() && destination != null) {
            particles(ParticleTypes.SPLASH, position().add(0, 0.15, 0), 4);
        }
        if (tickCount % 18 == 0 && wild && home != null && destination == null && onGround()) {
            BlockPos bank = nearestStop();
            BlockPos water = nearWater(level(), bank);
            if (water != null) {
                Vec3 foot = target(bank).lerp(Vec3.atCenterOf(water), 0.40);
                particles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.MUD.defaultBlockState()), foot, 3);
            }
        }
    }

    private boolean missingPost(BlockPos pos) {
        return pos != null && level().hasChunkAt(pos) && !level().getBlockState(pos).is(CrookedWater.SLIP_POST.get());
    }

    private void clearRoute() {
        if (paidBy != null) spawnAtLocation(Items.CLAY_BALL);
        paidBy = null;
        offeredStop = null;
        home = null;
        far = null;
        destination = null;
        route = List.of();
        retries = 0;
        setStage(0);
    }

    private BlockPos nearestStop() {
        return distanceToSqr(target(home)) <= distanceToSqr(target(far)) ? home : far;
    }

    private BlockPos landing(BlockPos stop) {
        if (stop == null || !level().hasChunkAt(stop)) return null;
        if (dryGround(level(), stop)) return stop;
        for (Direction dir : Direction.Plane.HORIZONTAL) {
            BlockPos beside = stop.relative(dir);
            if (dryGround(level(), beside)) return beside;
        }
        return null;
    }

    private Vec3 target(BlockPos stop) {
        BlockPos ground = landing(stop);
        return Vec3.atBottomCenterOf(ground == null ? stop : ground);
    }

    private boolean startTrip(BlockPos to) {
        List<BlockPos> path = findRoute(to);
        if (path.isEmpty()) return false;
        route = path;
        destination = to;
        nextStep = 0;
        stuck = 0;
        return true;
    }

    private void travelRoute() {
        if (nextStep >= route.size()) {
            if (stuck++ % 20 != 0) return;
            if (retries++ >= 6) {
                finishTrip(false);
            } else if (!startTrip(destination)) {
                if (isInWater()) hover(blockPosition().getY() + 0.7);
            }
            return;
        }
        BlockPos step = route.get(nextStep);
        Vec3 point = waypoint(step);
        if (distanceToSqr(point) < 0.29) {
            if (++nextStep == route.size()) finishTrip(true);
            stuck = 0;
            retries = 0;
            return;
        }
        boolean dangerous = tickCount % 8 == 0 && !level().getEntitiesOfClass(Hemstitch.class,
            new AABB(step).inflate(5, 2, 5), hunter -> hunter.poseStage() == 1 && hunter.nearLine(point, 1.05)).isEmpty();
        if (++stuck > 55 || !passable(step) || dangerous) {
            route = List.of();
            nextStep = 0;
            stuck = 0;
            return;
        }
        steer(point, isInWater() ? 0.19 : 0.16);
    }

    private void finishTrip(boolean arrived) {
        BlockPos stop = destination;
        destination = null;
        route = List.of();
        retries = 0;
        if (isVehicle()) {
            Entity rider = getFirstPassenger();
            ejectPassengers();
            if (arrived && rider != null && landing(stop) != null) {
                Vec3 ground = target(stop);
                rider.teleportTo(ground.x, ground.y, ground.z);
            }
        }
        setStage(0);
        wait = 180;
    }

    private Vec3 waypoint(BlockPos pos) {
        return Vec3.atBottomCenterOf(pos).add(0, water(level(), pos) ? 0.72 : 0, 0);
    }

    private boolean passable(BlockPos pos) {
        if (!level().hasChunkAt(pos)) return false;
        if (dryGround(level(), pos)) return true;
        return water(level(), pos) && !water(level(), pos.above())
            && level().getBlockState(pos).getCollisionShape(level(), pos).isEmpty()
            && level().getBlockState(pos.above()).getCollisionShape(level(), pos.above()).isEmpty();
    }

    private List<BlockPos> findRoute(BlockPos to) {
        BlockPos end = landing(to);
        BlockPos from = blockPosition();
        if (end == null || from.distSqr(end) > 40 * 40) return List.of();
        List<Hemstitch> hunters = level().getEntitiesOfClass(Hemstitch.class, getBoundingBox().inflate(36, 6, 36), Hemstitch::blocksRoute);
        Queue<BlockPos> frontier = new ArrayDeque<>();
        Map<BlockPos, BlockPos> previous = new HashMap<>();
        frontier.add(from);
        previous.put(from, from);
        while (!frontier.isEmpty() && previous.size() < 3800) {
            BlockPos current = frontier.remove();
            if (current.equals(end)) {
                List<BlockPos> path = new ArrayList<>();
                for (BlockPos p = end; !p.equals(from); p = previous.get(p)) path.add(p);
                if (path.isEmpty()) path.add(end);
                return path.reversed();
            }
            for (Direction dir : Direction.Plane.HORIZONTAL) {
                for (int dy : new int[]{0, -1, 1}) {
                    BlockPos next = current.relative(dir).offset(0, dy, 0);
                    if (Math.abs(next.getY() - from.getY()) > 3 || next.distSqr(from) > 40 * 40
                        || previous.containsKey(next) || !passable(next)) continue;
                    if (hunters.stream().anyMatch(hunter -> hunter.nearLine(waypoint(next), 1.05))) continue;
                    previous.put(next, current);
                    frontier.add(next);
                }
            }
        }
        return List.of();
    }

    @Override public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("Shell", shell());
        tag.putBoolean("Wild", wild);
        tag.putBoolean("Discovered", discovered);
        if (home != null) tag.putLong("Home", home.asLong());
        if (far != null) tag.putLong("Far", far.asLong());
        if (destination != null) tag.putLong("Destination", destination.asLong());
        if (paidBy != null && offeredStop != null) {
            tag.putUUID("PaidBy", paidBy);
            tag.putLong("OfferedStop", offeredStop.asLong());
            tag.putInt("FareTicks", wait);
        }
    }

    @Override public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Shell")) entityData.set(SHELL, Math.clamp(tag.getInt("Shell"), -1, Boat.Type.BAMBOO.ordinal()));
        if (tag.contains("Wild")) wild = tag.getBoolean("Wild");
        discovered = tag.getBoolean("Discovered");
        if (tag.contains("Home")) home = BlockPos.of(tag.getLong("Home"));
        if (tag.contains("Far")) far = BlockPos.of(tag.getLong("Far"));
        if (tag.contains("Destination")) destination = BlockPos.of(tag.getLong("Destination"));
        if (tag.hasUUID("PaidBy") && tag.contains("OfferedStop")) {
            paidBy = tag.getUUID("PaidBy");
            offeredStop = BlockPos.of(tag.getLong("OfferedStop"));
            wait = Math.max(1, tag.getInt("FareTicks"));
            setStage(1);
        } else if (destination != null) setStage(2);
    }
}
