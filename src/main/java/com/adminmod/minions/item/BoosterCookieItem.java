package com.adminmod.minions.item;

import eu.pb4.polymer.core.api.item.PolymerItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import eu.pb4.polymer.core.api.utils.PacketContext;

public class BoosterCookieItem extends Item implements PolymerItem {
    public BoosterCookieItem(Settings settings) {
        super(settings);
    }

    @Override
    public Item getPolymerItem(ItemStack itemStack, PacketContext context) {
        return Items.COOKIE;
    }

    @Override
    public Text getName(ItemStack stack) {
        return Text.literal("Booster Cookie").formatted(Formatting.GOLD);
    }
}
