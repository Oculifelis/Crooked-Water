package com.oculifelis.crookedwater;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.*;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.*;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.*;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.*;
import net.neoforged.neoforge.gametest.*;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@GameTestHolder(CrookedWater.ID)
@PrefixGameTestTemplate(false)
public class RiverGameTests {
    private static final String BEND = "test_bend";

    @GameTest(template = "ferry_bend", timeoutTicks = 450)
    public static void demoCrossing(GameTestHelper test) {
        var level = test.getLevel();
        var bounds = new AABB(test.absoluteVec(new Vec3(0, 1, 0)), test.absoluteVec(new Vec3(16, 8, 14)));
        test.assertTrue(level.getEntitiesOfClass(Bobbin.class, bounds).size() == 6, "Missing the demo's school of six Bobbins");
        test.assertTrue(level.getEntitiesOfClass(Hemstitch.class, bounds).size() == 1, "Missing the demo's Hemstitch");
        test.assertTrue(level.getEntitiesOfClass(Kilnmouth.class, bounds).size() == 1, "Missing the demo's Kilnmouth");
        var crabs = level.getEntitiesOfClass(Punt.class, bounds);
        test.assertTrue(crabs.size() == 1, "Missing the demo's Punt");
        test.succeedWhen(() -> test.assertTrue(test.relativeVec(crabs.getFirst().position()).z > 9,
            "The demo's wild Punt has not crossed"));
    }

    @GameTest(template = BEND)
    public static void naturalSpawns(GameTestHelper test) {
        var level = test.getLevel();
        BlockPos pool = test.absolutePos(new BlockPos(7, 2, 6));
        Bobbin fish = CrookedWater.BOBBIN.get().create(level);
        fish.moveTo(pool.getX() + 0.5, pool.getY(), pool.getZ() + 0.5);
        test.assertTrue(fish.checkSpawnObstruction(level), "Water obstructs a Bobbin's natural spawn");
        test.assertTrue(SpawnPlacements.checkSpawnRules(CrookedWater.BOBBIN.get(), level, MobSpawnType.NATURAL, pool, level.random),
            "Bobbin placement rules did not recognize surface water");
        BlockPos bank = test.absolutePos(new BlockPos(7, 3, 3));
        test.assertTrue(SpawnPlacements.checkSpawnRules(CrookedWater.KILNMOUTH.get(), level, MobSpawnType.NATURAL, bank, level.random),
            "Kilnmouth placement rules did not recognize the bank");
        var river = level.registryAccess().registryOrThrow(net.minecraft.core.registries.Registries.BIOME)
            .getOrThrow(net.minecraft.world.level.biome.Biomes.RIVER);
        for (var entity : CrookedWater.ENTITIES.getEntries()) {
            var type = entity.get();
            test.assertTrue(river.getMobSettings().getMobs(type.getCategory()).unwrap().stream().anyMatch(entry -> entry.type == type),
                "Missing river spawn entry for " + entity.getId());
        }
        test.succeed();
    }

    @GameTest(template = BEND, timeoutTicks = 300)
    public static void ferry(GameTestHelper test) {
        BlockPos start = new BlockPos(4, 3, 3);
        BlockPos end = new BlockPos(4, 3, 9);
        test.setBlock(start, CrookedWater.SLIP_POST.get());
        test.setBlock(end, CrookedWater.SLIP_POST.get());
        Punt punt = test.spawn(CrookedWater.PUNT.get(), new Vec3(4.5, 3, 2.5));
        CompoundTag bare = new CompoundTag();
        bare.putInt("Shell", -1);
        bare.putBoolean("Wild", false);
        punt.readAdditionalSaveData(bare);
        Player player = test.makeMockPlayer(GameType.SURVIVAL);
        player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.CHERRY_BOAT));
        InteractionResult offered = punt.mobInteract(player, InteractionHand.MAIN_HAND);
        test.assertTrue(punt.shell() == Boat.Type.CHERRY.ordinal(), "Punt did not equip the offered hull. Result " + offered
            + ", bank " + test.getBlockState(start.relative(Direction.NORTH).below())
            + ", dry " + RiverMob.dryGround(test.getLevel(), test.absolutePos(start.relative(Direction.NORTH))));
        test.assertTrue(player.getMainHandItem().isEmpty(), "Boat offer failed to consume its input");
        test.assertTrue(punt.call(player, test.absolutePos(end)), "Second slip failed to link");
        Vec3 landing = Vec3.atCenterOf(test.absolutePos(end));
        test.startSequence().thenWaitUntil(() -> {
            test.assertTrue(punt.distanceToSqr(landing) < 2.7 && !punt.saveWithoutId(new CompoundTag()).contains("Destination"),
                "Punt did not reach the far bank");
            player.setPos(punt.position().add(0, 0, 1));
            player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.CLAY_BALL));
            punt.mobInteract(player, InteractionHand.MAIN_HAND);
            test.assertTrue(punt.ready() && player.getMainHandItem().isEmpty(), "Punt did not accept the fare");
            punt.mobInteract(player, InteractionHand.MAIN_HAND);
            test.assertTrue(player.isPassenger(), "Player did not board the Punt");
        }).thenWaitUntil(() -> {
            test.assertTrue(!player.isPassenger() && player.distanceToSqr(Vec3.atCenterOf(test.absolutePos(start))) < 3,
                "Punt did not deliver the player: " + test.relativeVec(punt.position()));
        }).thenSucceed();
    }

    @GameTest(template = BEND, timeoutTicks = 180)
    public static void harvestSilk(GameTestHelper test) {
        Hemstitch hunter = test.spawn(CrookedWater.HEMSTITCH.get(), new Vec3(7.5, 2.55, 6.5));
        Boat lure = test.spawn(EntityType.BOAT, new Vec3(7.5, 2.8, 6.5));
        for (int tick = 1; tick <= 70; tick++) test.runAtTickTime(tick, () -> {
            Vec3 bait = test.absoluteVec(new Vec3(7.55, 2.8, 6.5));
            lure.setPos(bait);
            lure.setDeltaMovement(0.07, 0, 0);
        });
        Player player = test.makeMockPlayer(GameType.SURVIVAL);
        player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.SHEARS));
        test.succeedWhen(() -> {
            test.assertTrue(hunter.poseStage() == 2, "Hemstitch has not struck: " + test.relativeVec(hunter.position())
                + ", stage " + hunter.poseStage() + ", anchored " + hunter.blocksRoute());
            hunter.mobInteract(player, InteractionHand.MAIN_HAND);
            test.assertTrue(player.getInventory().contains(new ItemStack(CrookedWater.SILK.get())), "Silk did not go to the player");
        });
    }

    @GameTest(template = BEND, timeoutTicks = 140)
    public static void pottery(GameTestHelper test) {
        test.setBlock(new BlockPos(5, 3, 2), Blocks.CAMPFIRE);
        Kilnmouth potter = test.spawn(CrookedWater.KILNMOUTH.get(), new Vec3(5.5, 3, 3.5));
        Vec3 clay = potter.position().add(0.2, 0.2, 0);
        test.getLevel().addFreshEntity(new ItemEntity(test.getLevel(), clay.x, clay.y, clay.z, new ItemStack(Items.CLAY_BALL)));
        test.succeedWhen(() -> test.assertTrue(!test.getLevel().getEntitiesOfClass(ItemEntity.class, potter.getBoundingBox().inflate(3),
            item -> item.getItem().is(CrookedWater.POT_ITEM.get())).isEmpty(), "Clay was not fired"));
    }

    @GameTest(template = BEND, timeoutTicks = 140)
    public static void gulpPot(GameTestHelper test) {
        BlockPos pos = new BlockPos(6, 2, 4);
        test.setBlock(pos, CrookedWater.GULP_POT.get().defaultBlockState()
            .setValue(GulpPotBlock.FACING, Direction.SOUTH).setValue(GulpPotBlock.WATERLOGGED, true));
        BlockPos below = pos.below();
        test.setBlock(below, Blocks.HOPPER);
        Vec3 mouth = test.absoluteVec(new Vec3(6.5, 2.45, 5.5));
        ItemEntity target = new ItemEntity(test.getLevel(), mouth.x, mouth.y, mouth.z, new ItemStack(Items.FLINT, 2));
        target.setDeltaMovement(Vec3.ZERO);
        test.getLevel().addFreshEntity(target);
        test.succeedWhen(() -> {
            net.minecraft.world.Container hopper = (net.minecraft.world.Container) test.getLevel().getBlockEntity(test.absolutePos(below));
            test.assertTrue(hopper.getItem(0).is(Items.FLINT), "Hopper has not emptied the gulp pot");
        });
    }

    @GameTest(template = BEND, timeoutTicks = 180)
    public static void fishing(GameTestHelper test) {
        test.spawn(CrookedWater.BOBBIN.get(), new Vec3(7.5, 2.63, 6.5));
        Bobbin fish = test.spawn(CrookedWater.BOBBIN.get(), new Vec3(7.5, 2.63, 7.5));
        Player player = test.makeMockPlayer(GameType.SURVIVAL);
        player.setPos(test.absoluteVec(new Vec3(7.5, 3, 9.5)));
        player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.FISHING_ROD));
        FishingHook hook = new FishingHook(player, test.getLevel(), 0, 0);
        hook.setPos(fish.position().add(0, 0.09, 0));
        hook.setDeltaMovement(Vec3.ZERO);
        test.getLevel().addFreshEntity(hook);
        test.succeedWhen(() -> {
            test.assertTrue(!test.getLevel().getEntitiesOfClass(Bobbin.class, fish.getBoundingBox().inflate(7),
                other -> other.poseStage() == 2).isEmpty(), "No Bobbin rolled for the reel window. Hook alive " + hook.isAlive()
                    + ", hook " + test.relativeVec(hook.position()) + ", Bobbin " + test.relativeVec(fish.position())
                    + ", stage " + fish.poseStage() + ", caught " + hook.getHookedIn());
            test.assertTrue(player.fishing == hook && hook.isAlive(), "The stolen hook was lost");
            var event = new PlayerInteractEvent.RightClickItem(player, InteractionHand.MAIN_HAND);
            Bobbin.onRodUse(event);
            test.assertTrue(event.isCanceled() && !hook.isAlive(), "Successful reel did not release the hook");
            test.assertTrue(!test.getLevel().getEntitiesOfClass(ItemEntity.class, fish.getBoundingBox().inflate(8)).isEmpty(), "Successful reel did not return salvage");
        });
    }

    @GameTest(template = BEND, timeoutTicks = 170)
    public static void floodVisitor(GameTestHelper test) {
        Longwake visitor = test.spawn(CrookedWater.LONGWAKE.get(), new Vec3(8.5, 2.65, 6.7));
        Boat boat = test.spawn(EntityType.BOAT, new Vec3(8.5, 2.8, 7));
        for (int tick = 2; tick <= 65; tick++) {
            int step = tick;
            test.runAtTickTime(tick, () -> {
                Vec3 position = test.absoluteVec(new Vec3(8.5, 1.8, Math.min(8.75, 7 + step * 0.09)));
                boat.setPos(position);
                boat.setDeltaMovement(0, 0, 0.10);
            });
        }
        test.succeedWhen(() -> test.assertTrue(!test.getLevel().getEntitiesOfClass(ItemEntity.class, visitor.getBoundingBox().inflate(5),
            item -> item.getItem().is(CrookedWater.PARCEL.get())).isEmpty(), "Visitor has not coughed up a parcel: " + test.relativeVec(visitor.position())));
    }

    @GameTest(template = BEND, timeoutTicks = 100)
    public static void dockSignal(GameTestHelper test) {
        BlockPos first = new BlockPos(11, 3, 3);
        BlockPos second = new BlockPos(11, 3, 9);
        test.setBlock(first, CrookedWater.SLIP_POST.get());
        test.setBlock(second, CrookedWater.SLIP_POST.get());
        DockBlock dock = CrookedWater.SLIP_POST.get();
        Player player = test.makeMockPlayer(GameType.SURVIVAL);
        ItemStack silk = new ItemStack(CrookedWater.SILK.get());
        for (BlockPos local : new BlockPos[]{first, second}) {
            BlockPos pos = test.absolutePos(local);
            dock.useItemOn(silk, test.getLevel().getBlockState(pos), test.getLevel(), pos, player, InteractionHand.MAIN_HAND,
                new BlockHitResult(Vec3.atCenterOf(pos), Direction.UP, pos, true));
        }
        test.assertTrue(silk.isEmpty(), "Silk did not connect across the channel");
        test.spawn(EntityType.BOAT, new Vec3(11.5, 2.84, 6.5));
        test.succeedWhen(() -> test.assertTrue(test.getLevel().getBlockState(test.absolutePos(second))
            .getValue(DockBlock.POWERED), "Slip post did not emit a pulse"));
    }

    @GameTest(template = BEND)
    public static void wakeVane(GameTestHelper test) {
        BlockPos vane = new BlockPos(10, 3, 3);
        test.setBlock(vane, CrookedWater.WAKE_VANE.get());
        Boat boat = test.spawn(EntityType.BOAT, new Vec3(10.5, 2.65, 6.5));
        for (int tick = 1; tick <= 30; tick++) test.runAtTickTime(tick, () -> {
            boat.setPos(test.absoluteVec(new Vec3(10.5, 2.65, 6.5)));
            boat.setDeltaMovement(0.08, 0, 0);
        });
        test.succeedWhen(() -> test.assertTrue(test.getLevel().getBlockState(test.absolutePos(vane))
            .getValue(DockBlock.FACING) == Direction.SOUTH, "Vane did not point toward the passing boat"));
    }
}
