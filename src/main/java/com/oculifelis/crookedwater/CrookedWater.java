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
import net.neoforged.fml.common.Mod;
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
    static final DeferredHolder<EntityType<?>, EntityType<Punt>> PUNT = entity("punt",
        EntityType.Builder.<Punt>of(Punt::new, MobCategory.WATER_CREATURE).sized(0.98F, 0.96F).passengerAttachments(0.83F).clientTrackingRange(10));
    static final DeferredHolder<EntityType<?>, EntityType<Hemstitch>> HEMSTITCH = entity("hemstitch",
        EntityType.Builder.<Hemstitch>of(Hemstitch::new, MobCategory.WATER_AMBIENT).sized(1.2F, 0.50F).clientTrackingRange(10));
    static final DeferredHolder<EntityType<?>, EntityType<Bobbin>> BOBBIN = entity("bobbin",
        EntityType.Builder.<Bobbin>of(Bobbin::new, MobCategory.WATER_AMBIENT).sized(0.35F, 0.42F));
    static final DeferredHolder<EntityType<?>, EntityType<Kilnmouth>> KILNMOUTH = entity("kilnmouth",
        EntityType.Builder.<Kilnmouth>of(Kilnmouth::new, MobCategory.WATER_AMBIENT).sized(0.76F, 0.75F));
    static final DeferredHolder<EntityType<?>, EntityType<Longwake>> LONGWAKE = entity("longwake",
        EntityType.Builder.<Longwake>of(Longwake::new, MobCategory.WATER_CREATURE).sized(2.8F, 1.28F).clientTrackingRange(12));

    static final DeferredBlock<DockBlock> SLIP_POST = BLOCKS.register("slip_post",
        () -> new DockBlock(BlockBehaviour.Properties.of().strength(1.4F).noOcclusion()));
    static final DeferredBlock<GulpPotBlock> GULP_POT = BLOCKS.register("gulp_pot",
        () -> new GulpPotBlock(BlockBehaviour.Properties.of().strength(0.6F).noOcclusion()));
    static final DeferredBlock<DockBlock> WAKE_VANE = BLOCKS.register("wake_vane",
        () -> new DockBlock(BlockBehaviour.Properties.of().strength(1.0F).noOcclusion()));
    static final DeferredHolder<BlockEntityType<?>, BlockEntityType<DockBlock.Post>> POST =
        TILES.register("dock", () -> BlockEntityType.Builder.of(DockBlock.Post::new, SLIP_POST.get(), WAKE_VANE.get()).build(null));
    static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GulpPotBlock.Pot>> POT =
        TILES.register("gulp_pot", () -> BlockEntityType.Builder.of(GulpPotBlock.Pot::new, GULP_POT.get()).build(null));

    static final DeferredItem<BlockItem> SLIP_ITEM = ITEMS.registerSimpleBlockItem(SLIP_POST);
    static final DeferredItem<BlockItem> POT_ITEM = ITEMS.registerSimpleBlockItem(GULP_POT);
    static final DeferredItem<BlockItem> VANE_ITEM = ITEMS.registerSimpleBlockItem(WAKE_VANE);
    static final DeferredItem<Item> SILK = ITEMS.registerSimpleItem("silk_span");
    static final DeferredItem<Item> SOFT_CUP = ITEMS.registerSimpleItem("soft_cup");
    static final DeferredItem<Item> PARCEL = ITEMS.register("waterlogged_parcel", RiverParcel::new);

    public CrookedWater(IEventBus bus) {
        ENTITIES.register(bus);
        BLOCKS.register(bus);
        ITEMS.register(bus);
        TILES.register(bus);
        egg("punt", PUNT, 0x72523b, 0xdf8d81);
        egg("hemstitch", HEMSTITCH, 0x52613d, 0xeff3c3);
        egg("bobbin", BOBBIN, 0xdb3328, 0xf8d7a9);
        egg("kilnmouth", KILNMOUTH, 0xb96125, 0xebaa54);
        egg("longwake", LONGWAKE, 0x273741, 0xa7b3a6);
        bus.addListener(this::attributes);
        bus.addListener(this::placements);
        bus.addListener(this::creativeTab);
        bus.addListener(this::capabilities);
        NeoForge.EVENT_BUS.addListener(Bobbin::onRodUse);
        NeoForge.EVENT_BUS.addListener(GulpPotBlock::allowFilterSample);
        NeoForge.EVENT_BUS.addListener(Longwake::trackRain);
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
            event.accept(SLIP_ITEM);
            event.accept(POT_ITEM);
            event.accept(VANE_ITEM);
            event.accept(SILK);
            event.accept(SOFT_CUP);
            event.accept(PARCEL);
        }
    }

    private void capabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, POT.get(),
            (pot, side) -> new SidedInvWrapper(pot, side == null ? Direction.DOWN : side));
    }

    private void attributes(EntityAttributeCreationEvent event) {
        event.put(PUNT.get(), riverAttributes(22).build());
        event.put(HEMSTITCH.get(), riverAttributes(16).build());
        event.put(BOBBIN.get(), riverAttributes(5).build());
        event.put(KILNMOUTH.get(), riverAttributes(14).build());
        event.put(LONGWAKE.get(), riverAttributes(44).add(Attributes.KNOCKBACK_RESISTANCE, 0.9).build());
    }

    private AttributeSupplier.Builder riverAttributes(int health) {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, health).add(Attributes.MOVEMENT_SPEED, 0.22).add(Attributes.STEP_HEIGHT, 1.0);
    }

    private void placements(RegisterSpawnPlacementsEvent event) {
        event.register(PUNT.get(), SpawnPlacementTypes.NO_RESTRICTIONS, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
            (type, level, reason, pos, random) -> RiverMob.bankSpawn(type, level, pos, 30), RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(HEMSTITCH.get(), SpawnPlacementTypes.NO_RESTRICTIONS, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
            (type, level, reason, pos, random) -> RiverMob.bankSpawn(type, level, pos, 24), RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(KILNMOUTH.get(), SpawnPlacementTypes.NO_RESTRICTIONS, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
            (type, level, reason, pos, random) -> RiverMob.bankSpawn(type, level, pos, 20), RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(BOBBIN.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
            (type, level, reason, pos, random) -> !level.getFluidState(pos.above()).is(FluidTags.WATER),
            RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(LONGWAKE.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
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
