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
        if (level.isClientSide) return InteractionResultHolder.success(parcel);
        ItemStack vane = new ItemStack(CrookedWater.VANE_ITEM.get());
        ItemStack nuggets = new ItemStack(Items.IRON_NUGGET, 3 + level.random.nextInt(5));
        parcel.consume(1, player);
        // The server empties the hand when the returned stack is empty, so the last parcel hands back the vane
        // itself instead of leaving it in the slot that is about to be cleared.
        ItemStack result = parcel;
        if (parcel.isEmpty()) {
            player.setItemInHand(hand, vane);
            result = vane;
        } else player.getInventory().placeItemBackInInventory(vane);
        player.getInventory().placeItemBackInInventory(nuggets);
        player.playSound(SoundEvents.BUNDLE_DROP_CONTENTS, 0.8F, 1.0F);
        return InteractionResultHolder.consume(result);
    }
}
