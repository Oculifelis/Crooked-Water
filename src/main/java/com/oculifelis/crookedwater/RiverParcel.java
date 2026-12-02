package com.oculifelis.crookedwater;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;

final class RiverParcel extends Item {
    RiverParcel() { super(new Item.Properties().stacksTo(16)); }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack parcel = player.getItemInHand(hand);
        if (!level.isClientSide) {
            parcel.consume(1, player);
            player.getInventory().placeItemBackInInventory(new ItemStack(CrookedWater.VANE_ITEM.get()));
            player.getInventory().placeItemBackInInventory(new ItemStack(Items.IRON_NUGGET, 3 + level.random.nextInt(5)));
            player.playSound(SoundEvents.BUNDLE_DROP_CONTENTS, 0.8F, 1.0F);
        }
        return InteractionResultHolder.sidedSuccess(parcel, level.isClientSide);
    }
}
