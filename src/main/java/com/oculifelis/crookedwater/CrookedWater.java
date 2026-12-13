package com.oculifelis.crookedwater;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.capabilities.*;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.*;
import net.neoforged.neoforge.items.wrapper.SidedInvWrapper;
import net.neoforged.neoforge.registries.*;

@Mod(CrookedWater.ID)
public class CrookedWater {
    public static final String ID = "crooked_water";
    static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(Registries.ENTITY_TYPE, ID);
    static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(ID);
    static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ID);
    static final DeferredRegister<BlockEntityType<?>> TILES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, ID);
    static DeferredHolder<EntityType<?>, EntityType<Punt>> PUNT;
    static DeferredHolder<EntityType<?>, EntityType<Hemstitch>> HEMSTITCH;
    static DeferredHolder<EntityType<?>, EntityType<Bobbin>> BOBBIN;
    static DeferredHolder<EntityType<?>, EntityType<Kilnmouth>> KILNMOUTH;
    static DeferredHolder<EntityType<?>, EntityType<Longwake>> LONGWAKE;
    static DeferredBlock<DockBlock> SLIP_POST;
    static DeferredBlock<GulpPotBlock> GULP_POT;
    static DeferredBlock<DockBlock> WAKE_VANE;
    static DeferredHolder<BlockEntityType<?>, BlockEntityType<DockBlock.Post>> POST;
    static DeferredHolder<BlockEntityType<?>, BlockEntityType<GulpPotBlock.Pot>> POT;
    static DeferredItem<BlockItem> SLIP_ITEM;
    static DeferredItem<BlockItem> POT_ITEM;
    static DeferredItem<BlockItem> VANE_ITEM;
    static DeferredItem<Item> SILK;
    static DeferredItem<Item> SOFT_CUP;
    static DeferredItem<Item> PARCEL;
    private static final DeferredRegister<com.mojang.serialization.MapCodec<? extends net.neoforged.neoforge.common.conditions.ICondition>> CONDITIONS =
        DeferredRegister.create(NeoForgeRegistries.Keys.CONDITION_CODECS, ID);

    public CrookedWater(IEventBus bus, ModContainer container) {
        container.registerConfig(ModConfig.Type.STARTUP, RiverConfig.SPEC);
        CONDITIONS.register("group", () -> GroupCondition.CODEC);
        if (RiverConfig.on("punt")) {
            PUNT = entity("punt", EntityType.Builder.<Punt>of(Punt::new, MobCategory.WATER_CREATURE).sized(0.98F, 0.96F).passengerAttachments(0.83F).clientTrackingRange(10));
            egg("punt", PUNT, 0x72523b, 0xdf8d81);
        }
        if (RiverConfig.on("hemstitch")) {
            HEMSTITCH = entity("hemstitch", EntityType.Builder.<Hemstitch>of(Hemstitch::new, MobCategory.WATER_AMBIENT).sized(1.2F, 0.50F).clientTrackingRange(10));
            egg("hemstitch", HEMSTITCH, 0x52613d, 0xeff3c3);
        }
        if (RiverConfig.on("bobbin")) {
            BOBBIN = entity("bobbin", EntityType.Builder.<Bobbin>of(Bobbin::new, MobCategory.WATER_AMBIENT).sized(0.35F, 0.42F));
            egg("bobbin", BOBBIN, 0xdb3328, 0xf8d7a9);
            NeoForge.EVENT_BUS.addListener(Bobbin::onRodUse);
        }
        if (RiverConfig.on("kilnmouth")) {
            KILNMOUTH = entity("kilnmouth", EntityType.Builder.<Kilnmouth>of(Kilnmouth::new, MobCategory.WATER_AMBIENT).sized(0.76F, 0.75F));
            egg("kilnmouth", KILNMOUTH, 0xb96125, 0xebaa54);
        }
        if (RiverConfig.on("longwake")) {
            LONGWAKE = entity("longwake", EntityType.Builder.<Longwake>of(Longwake::new, MobCategory.WATER_CREATURE).sized(2.8F, 1.28F).clientTrackingRange(12));
            egg("longwake", LONGWAKE, 0x273741, 0xa7b3a6);
            PARCEL = ITEMS.register("waterlogged_parcel", RiverParcel::new);
            NeoForge.EVENT_BUS.addListener(Longwake::trackRain);
        }
        if (RiverConfig.on("docks")) {
            SLIP_POST = BLOCKS.register("slip_post", () -> new DockBlock(BlockBehaviour.Properties.of().strength(1.4F).noOcclusion()));
            WAKE_VANE = BLOCKS.register("wake_vane", () -> new DockBlock(BlockBehaviour.Properties.of().strength(1.0F).noOcclusion()));
            POST = TILES.register("dock", () -> BlockEntityType.Builder.of(DockBlock.Post::new, SLIP_POST.get(), WAKE_VANE.get()).build(null));
            SLIP_ITEM = ITEMS.registerSimpleBlockItem(SLIP_POST);
            VANE_ITEM = ITEMS.registerSimpleBlockItem(WAKE_VANE);
            SILK = ITEMS.registerSimpleItem("silk_span");
        }
        if (RiverConfig.on("gulp_pots")) {
            GULP_POT = BLOCKS.register("gulp_pot", () -> new GulpPotBlock(BlockBehaviour.Properties.of().strength(0.6F).noOcclusion()));
            POT = TILES.register("gulp_pot", () -> BlockEntityType.Builder.of(GulpPotBlock.Pot::new, GULP_POT.get()).build(null));
            POT_ITEM = ITEMS.registerSimpleBlockItem(GULP_POT);
            SOFT_CUP = ITEMS.registerSimpleItem("soft_cup");
            NeoForge.EVENT_BUS.addListener(GulpPotBlock::allowFilterSample);
        }
        ENTITIES.register(bus);
        BLOCKS.register(bus);
        ITEMS.register(bus);
        TILES.register(bus);
        CONDITIONS.register(bus);
        bus.addListener(this::attributes);
        bus.addListener(this::placements);
        bus.addListener(this::creativeTab);
        bus.addListener(this::capabilities);
    }

    static boolean isSlipPost(net.minecraft.world.level.block.state.BlockState state) {
        return SLIP_POST != null && state.is(SLIP_POST.get());
    }

    /** One of the stack, or empty while that item's group is off. */
    static ItemStack stackOf(DeferredItem<? extends Item> item) {
        return item == null ? ItemStack.EMPTY : new ItemStack(item.get());
    }

    static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(ID, path);
    }

    private static <T extends Mob> DeferredHolder<EntityType<?>, EntityType<T>> entity(String name, EntityType.Builder<T> builder) {
        return ENTITIES.register(name, () -> builder.build(id(name).toString()));
    }

    private void egg(String name, DeferredHolder<EntityType<?>, ? extends EntityType<? extends Mob>> type, int body, int spots) {
        ITEMS.register(name + "_spawn_egg", () -> new DeferredSpawnEggItem(type, body, spots, new Item.Properties()));
    }

    private void creativeTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey().equals(CreativeModeTabs.SPAWN_EGGS)) {
            ITEMS.getEntries().stream().filter(item -> item.getId().getPath().endsWith("_spawn_egg"))
                .forEach(item -> event.accept(item.get()));
        }
        if (event.getTabKey().equals(CreativeModeTabs.TOOLS_AND_UTILITIES)) {
            for (DeferredItem<? extends Item> item : java.util.Arrays.asList(SLIP_ITEM, POT_ITEM, VANE_ITEM, SILK, SOFT_CUP, PARCEL)) {
                if (item != null) event.accept(item);
            }
        }
    }

    private void capabilities(RegisterCapabilitiesEvent event) {
        if (POT == null) return;
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, POT.get(),
            (pot, side) -> new SidedInvWrapper(pot, side == null ? Direction.DOWN : side));
    }

    private void attributes(EntityAttributeCreationEvent event) {
        if (PUNT != null) event.put(PUNT.get(), riverAttributes(22).build());
        if (HEMSTITCH != null) event.put(HEMSTITCH.get(), riverAttributes(16).build());
        if (BOBBIN != null) event.put(BOBBIN.get(), riverAttributes(5).build());
        if (KILNMOUTH != null) event.put(KILNMOUTH.get(), riverAttributes(14).build());
        if (LONGWAKE != null) event.put(LONGWAKE.get(), riverAttributes(44).add(Attributes.KNOCKBACK_RESISTANCE, 0.9).build());
    }

    private AttributeSupplier.Builder riverAttributes(int health) {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, health).add(Attributes.MOVEMENT_SPEED, 0.22).add(Attributes.STEP_HEIGHT, 1.0);
    }

    private void placements(RegisterSpawnPlacementsEvent event) {
        if (PUNT != null) event.register(PUNT.get(), SpawnPlacementTypes.NO_RESTRICTIONS, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
            (type, level, reason, pos, random) -> RiverMob.bankSpawn(type, level, pos, 30), RegisterSpawnPlacementsEvent.Operation.REPLACE);
        if (HEMSTITCH != null) event.register(HEMSTITCH.get(), SpawnPlacementTypes.NO_RESTRICTIONS, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
            (type, level, reason, pos, random) -> RiverMob.bankSpawn(type, level, pos, 24), RegisterSpawnPlacementsEvent.Operation.REPLACE);
        if (KILNMOUTH != null) event.register(KILNMOUTH.get(), SpawnPlacementTypes.NO_RESTRICTIONS, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
            (type, level, reason, pos, random) -> RiverMob.bankSpawn(type, level, pos, 20), RegisterSpawnPlacementsEvent.Operation.REPLACE);
        if (BOBBIN != null) event.register(BOBBIN.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
            (type, level, reason, pos, random) -> !level.getFluidState(pos.above()).is(FluidTags.WATER),
            RegisterSpawnPlacementsEvent.Operation.REPLACE);
        if (LONGWAKE != null) event.register(LONGWAKE.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
            (type, level, reason, pos, random) -> Longwake.canVisit(level, pos), RegisterSpawnPlacementsEvent.Operation.REPLACE);
    }

    static Boat.Type boatType(Item item) {
        for (Boat.Type wood : Boat.Type.values()) {
            if (boatItem(wood) == item) return wood;
        }
        return null;
    }

    static Item boatItem(Boat.Type wood) {
        return switch (wood) {
            case OAK -> Items.OAK_BOAT;
            case SPRUCE -> Items.SPRUCE_BOAT;
            case BIRCH -> Items.BIRCH_BOAT;
            case JUNGLE -> Items.JUNGLE_BOAT;
            case ACACIA -> Items.ACACIA_BOAT;
            case CHERRY -> Items.CHERRY_BOAT;
            case DARK_OAK -> Items.DARK_OAK_BOAT;
            case MANGROVE -> Items.MANGROVE_BOAT;
            case BAMBOO -> Items.BAMBOO_RAFT;
            default -> null;
        };
    }
}
