package com.oculifelis.crookedwater;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.neoforged.neoforge.common.conditions.ICondition;

/** Data condition {@code {"type": "crooked_water:group", "group": "<name>"}}: true while that config group is on. */
record GroupCondition(String group) implements ICondition {
    static final MapCodec<GroupCondition> CODEC = RecordCodecBuilder.mapCodec(builder -> builder
        .group(Codec.STRING.fieldOf("group").forGetter(GroupCondition::group))
        .apply(builder, GroupCondition::new));

    @Override public boolean test(IContext context) { return RiverConfig.on(group); }

    @Override public MapCodec<? extends ICondition> codec() { return CODEC; }
}
