package com.oculifelis.crookedwater;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

final class Kilnmouth extends RiverMob {
    private BlockPos shelf;
    private int cups;
    private int firing;
    private int turn;
    private long lastDay = -1;
    private int gather;
    private int anger;
    private Player cupThief;

    Kilnmouth(EntityType<Kilnmouth> type, Level level) { super(type, level); }

    @Override protected void customServerAiStep() {
        if (shelf == null) {
            shelf = BlockPos.findClosestMatch(blockPosition(), 5, 3, p -> dryGround(level(), p) && nearWater(level(), p) != null)
                .orElse(null);
            if (shelf == null) return;
        }
        Vec3 workbench = Vec3.atBottomCenterOf(shelf);
        if (distanceToSqr(workbench) > 0.55) steer(workbench, 0.105);
        if (tickCount % 10 == 0 && !dryGround(level(), shelf)) {
            shelf = null;
            return;
        }
        if (anger > 0 && --anger == 0 && cupThief != null && cupThief.isAlive() && distanceToSqr(cupThief) < 36) {
            Vec3 here = position().add(0, 0.53, 0);
            Vec3 aim = cupThief.position().add(0, 0.8, 0).subtract(here).normalize();
            ItemEntity lump = new ItemEntity(level(), here.x, here.y, here.z, new ItemStack(Items.MUD));
            lump.setDeltaMovement(aim.scale(0.38).add(0, 0.17, 0));
            lump.setPickUpDelay(20);
            level().addFreshEntity(lump);
            cupThief = null;
        }

        long now = level().getDayTime();
        if (now / 24000 != lastDay) {
            lastDay = now / 24000;
            if (now % 24000 < 1200 && cups > 0) turn = 32;
        }
        if (turn > 0 && --turn > 0) {
            setStage(5 + cups);
            return;
        }

        if (tickCount % 10 == 0 && cups < 3) {
            for (ItemEntity item : level().getEntitiesOfClass(ItemEntity.class, getBoundingBox().inflate(1.6),
                entity -> entity.getItem().is(Items.CLAY_BALL))) {
                item.getItem().shrink(1);
                if (item.getItem().isEmpty()) item.discard();
                cups++;
                particles(ParticleTypes.POOF, position().add(0, 0.3, 0), 3);
                break;
            }
        }
        if (++gather >= 1800) {
            gather = 0;
            if (cups < 3 && BlockPos.findClosestMatch(shelf, 5, 2, p -> level().getBlockState(p).is(Blocks.CLAY)).isPresent()) cups++;
        }

        if (cups > 0 && tickCount % 90 == 0 && level().isRainingAt(shelf) && firing == 0) {
            cups--;
            particles(ParticleTypes.SPLASH, workbench.add(0, 0.25, 0), 8);
        }

        if (firing == 0 && cups > 0 && tickCount % 10 == 0 && campfire() != null) {
            cups--;
            firing = 80;
        }
        if (firing > 0 && --firing == 0) {
            if (campfire() != null) {
                if (CrookedWater.POT_ITEM != null) spawnAtLocation(CrookedWater.POT_ITEM.get());
                particles(ParticleTypes.CAMPFIRE_COSY_SMOKE, position().add(0, 0.55, 0), 5);
            } else {
                cups = Math.min(3, cups + 1);
            }
        }
        setStage(firing > 0 ? firing < 28 ? 5 : 4 : cups);
    }

    BlockPos shelf() { return shelf; }

    private BlockPos campfire() {
        return BlockPos.findClosestMatch(shelf, 3, 1,
            p -> level().getBlockState(p).hasProperty(CampfireBlock.LIT) && level().getBlockState(p).getValue(CampfireBlock.LIT))
            .orElse(null);
    }

    @Override protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);
        if (held.is(Items.CLAY_BALL) && cups < 3) {
            if (!level().isClientSide) {
                held.consume(1, player);
                cups++;
            }
            return InteractionResult.sidedSuccess(level().isClientSide);
        }
        if (held.isEmpty() && player.isShiftKeyDown() && (level().isClientSide ? poseStage() > 0 && poseStage() <= 3 : cups > 0)) {
            if (!level().isClientSide) {
                cups--;
                cupThief = player;
                anger = 10;
                player.getInventory().placeItemBackInInventory(CrookedWater.stackOf(CrookedWater.SOFT_CUP));
            }
            return InteractionResult.sidedSuccess(level().isClientSide);
        }
        return super.mobInteract(player, hand);
    }

    @Override public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (shelf != null) tag.putLong("Shelf", shelf.asLong());
        tag.putInt("Cups", cups);
        tag.putInt("Firing", firing);
        tag.putInt("Gather", gather);
        tag.putLong("TurnedDay", lastDay);
    }

    @Override public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Shelf")) shelf = BlockPos.of(tag.getLong("Shelf"));
        cups = Math.clamp(tag.getInt("Cups"), 0, 3);
        firing = Math.clamp(tag.getInt("Firing"), 0, 80);
        gather = Math.clamp(tag.getInt("Gather"), 0, 1800);
        lastDay = tag.contains("TurnedDay") ? tag.getLong("TurnedDay") : -1;
    }
}
