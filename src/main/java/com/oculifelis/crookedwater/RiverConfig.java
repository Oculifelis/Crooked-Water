package com.oculifelis.crookedwater;

import java.util.LinkedHashMap;
import java.util.Map;
import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * Startup switches, read once before anything registers. A creature or group that is off registers nothing: no entity type,
 * no spawn egg, no block or item, and every data file tagged with its {@code crooked_water:group} condition is skipped.
 */
final class RiverConfig {
    static final Map<String, ModConfigSpec.BooleanValue> GROUPS = new LinkedHashMap<>();
    static final ModConfigSpec SPEC;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
        builder.comment("One switch per creature. Changes apply after a restart.").push("creatures");
        group(builder, "punt", "Punts, the boat-carrying shells");
        group(builder, "hemstitch", "Hemstitches and their silk");
        group(builder, "bobbin", "Bobbins");
        group(builder, "kilnmouth", "Kilnmouths");
        group(builder, "longwake", "Longwakes and the waterlogged parcels they leave");
        builder.pop();
        builder.comment("Block groups. Changes apply after a restart.").push("groups");
        group(builder, "docks", "Slip posts, wake vanes and silk spans");
        group(builder, "gulp_pots", "Gulp pots and soft cups");
        builder.pop();
        SPEC = builder.build();
    }

    private RiverConfig() {}

    private static void group(ModConfigSpec.Builder builder, String name, String what) {
        GROUPS.put(name, builder.comment(what).define(name, true));
    }

    static boolean on(String group) {
        ModConfigSpec.BooleanValue value = GROUPS.get(group);
        if (value == null) return false;
        return !SPEC.isLoaded() || value.getAsBoolean();
    }
}
