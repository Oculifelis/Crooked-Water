package com.oculifelis.crookedwater;

import java.util.Comparator;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.*;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

final class Bobbin extends RiverMob {
    private static final EntityDataAccessor<Integer> HELD_HOOK = SynchedEntityData.defineId(Bobbin.class, EntityDataSerializers.INT);
    private FishingHook stolen;
    private int gameTicks;
    private int dive;
    private int scatter;
    private double surfaceY = Double.NaN;

    Bobbin(EntityType<Bobbin> type, Level level) { super(type, level); }

    @Override protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(HELD_HOOK, -1);
    }

    @Override public void tick() {
        super.tick();
        int hookId = entityData.get(HELD_HOOK);
        if (level().isClientSide && hookId >= 0 && level().getEntity(hookId) instanceof FishingHook hook) {
            moveLure(hook);
        }
    }

    @Override protected void customServerAiStep() {
        if (water(level(), blockPosition()) && !water(level(), blockPosition().above())) {
            surfaceY = blockPosition().getY() + level().getFluidState(blockPosition()).getHeight(level(), blockPosition());
        }
        if (Double.isNaN(surfaceY)) {
            if (isInWater()) setDeltaMovement(0, 0.11, 0);
            return;
        }
        if (tickCount % 4 == 0 && !level().getEntitiesOfClass(Hemstitch.class, getBoundingBox().inflate(9),
            hunter -> hunter.poseStage() == 1).isEmpty()) dive = 36;

        if (dive > 0 || scatter > 0) {
            dive = Math.max(0, dive - 1);
            scatter = Math.max(0, scatter - 1);
            setStage(3);
            release();
            hover(surfaceY - 0.75);
            return;
        }

        if (stolen != null && (!stolen.isAlive() || gameTicks >= 200 || stolen.distanceToSqr(this) > 36)) release();
        if (stolen == null && tickCount % 10 == 0) trySteal();
        if (stolen != null) {
            gameTicks++;
            setStage(gameTicks % 60 >= 43 ? 2 : 1);
            double angle = gameTicks * 0.11 + getId();
            drift(surfaceY - 0.27, angle, 0.055);
            moveLure(stolen);
            if (poseStage() == 2 && gameTicks % 4 == 0) particles(ParticleTypes.BUBBLE_POP, stolen.position(), 3);
        } else {
            boolean nearbyGame = !level().getEntitiesOfClass(Bobbin.class, getBoundingBox().inflate(7),
                other -> other.stolen != null).isEmpty();
            setStage(nearbyGame && (tickCount + getId() * 11) % 60 >= 54 ? 3 : 0);
            drift(surfaceY - (poseStage() == 3 ? 0.59 : 0.26), tickCount * 0.034 + getId(), 0.038);
        }
    }

    private void drift(double y, double angle, double speed) {
        Vec3 ahead = new Vec3(getX() + Math.cos(angle) * 0.7, y, getZ() + Math.sin(angle) * 0.7);
        if (water(level(), net.minecraft.core.BlockPos.containing(ahead))) steer(ahead, speed);
        else hover(y);
    }

    private void moveLure(FishingHook hook) {
        Vec3 lure = position().add(0, 0.28, 0);
        hook.setPos(lure.x, lure.y, lure.z);
        hook.setDeltaMovement(Vec3.ZERO);
    }

    private void trySteal() {
        stolen = level().getEntitiesOfClass(FishingHook.class, getBoundingBox().inflate(3.2), hook ->
            water(level(), BlockPos.containing(hook.position().subtract(0, 0.20, 0)))
                && hook.getPlayerOwner() != null && hook.getHookedIn() == null
                && level().getEntitiesOfClass(Bobbin.class, hook.getBoundingBox().inflate(7),
                    fish -> fish.stolen == hook).isEmpty()).stream()
            .min(Comparator.comparingDouble(this::distanceToSqr)).orElse(null);
        gameTicks = 0;
        if (stolen != null) entityData.set(HELD_HOOK, stolen.getId());
    }

    private void release() {
        if (stolen != null) {
            stolen = null;
            gameTicks = 0;
            entityData.set(HELD_HOOK, -1);
        }
    }

    static void onRodUse(PlayerInteractEvent.RightClickItem event) {
        Player player = event.getEntity();
        FishingHook hook = player.fishing;
        if (!(player.level() instanceof ServerLevel server) || hook == null || !event.getItemStack().is(Items.FISHING_ROD)) return;
        for (Bobbin fish : server.getEntitiesOfClass(Bobbin.class, hook.getBoundingBox().inflate(6), b -> b.stolen == hook)) {
            if (fish.poseStage() == 2) {
                Item scrap = switch (fish.random.nextInt(4)) {
                    case 0 -> Items.OAK_BUTTON;
                    case 1 -> Items.FLINT;
                    case 2 -> Items.STRING;
                    default -> Items.TRIPWIRE_HOOK;
                };
                ItemEntity catchItem = new ItemEntity(server, fish.getX(), fish.getY() + 0.38, fish.getZ(), new ItemStack(scrap));
                catchItem.setDeltaMovement(player.position().subtract(fish.position()).scale(0.09).add(0, 0.22, 0));
                server.addFreshEntity(catchItem);
                fish.scatter = 30;
            } else {
                for (Bobbin sibling : server.getEntitiesOfClass(Bobbin.class, fish.getBoundingBox().inflate(9))) sibling.scatter = 1200;
            }
            fish.release();
            hook.discard();
            event.getItemStack().hurtAndBreak(1, player, LivingEntity.getSlotForHand(event.getHand()));
            event.setCancellationResult(InteractionResult.SUCCESS);
            event.setCanceled(true);
            return;
        }
    }
}
