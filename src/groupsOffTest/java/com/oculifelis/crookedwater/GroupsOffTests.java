package com.oculifelis.crookedwater;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

/** Runs with every creature and group switch off: the game boots, and nothing from a disabled group is registered or loaded. */
@GameTestHolder(CrookedWater.ID)
@PrefixGameTestTemplate(false)
public class GroupsOffTests {
    @GameTest(template = "ferry_bend")
    public static void groupsOffRegisterNothing(GameTestHelper test) {
        for (String group : new String[] {"punt", "hemstitch", "bobbin", "kilnmouth", "longwake", "docks", "gulp_pots"}) {
            test.assertTrue(!RiverConfig.on(group), "Switch still on: " + group);
        }
        test.assertTrue(CrookedWater.PUNT == null && CrookedWater.LONGWAKE == null && CrookedWater.SLIP_POST == null
            && CrookedWater.GULP_POT == null && CrookedWater.PARCEL == null, "A disabled group was registered");
        for (String id : new String[] {"punt", "hemstitch", "bobbin", "kilnmouth", "longwake"}) {
            test.assertTrue(!BuiltInRegistries.ENTITY_TYPE.containsKey(CrookedWater.id(id)), "Entity registered: " + id);
            test.assertTrue(!BuiltInRegistries.ITEM.containsKey(CrookedWater.id(id + "_spawn_egg")), "Egg registered: " + id);
        }
        for (String id : new String[] {"slip_post", "wake_vane", "gulp_pot"}) {
            test.assertTrue(!BuiltInRegistries.BLOCK.containsKey(CrookedWater.id(id)), "Block registered: " + id);
        }
        for (String id : new String[] {"silk_span", "soft_cup", "waterlogged_parcel"}) {
            test.assertTrue(!BuiltInRegistries.ITEM.containsKey(CrookedWater.id(id)), "Item registered: " + id);
        }
        var access = test.getLevel().registryAccess();
        for (var key : access.registryOrThrow(NeoForgeRegistries.Keys.BIOME_MODIFIERS).keySet()) {
            test.assertTrue(!key.getNamespace().equals(CrookedWater.ID), "Biome modifier loaded: " + key);
        }
        test.succeed();
    }
}
