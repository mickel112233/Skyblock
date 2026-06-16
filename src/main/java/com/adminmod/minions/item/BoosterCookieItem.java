package com.adminmod.minions.item;
import eu.pb4.polymer.core.api.item.PolymerItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public class BoosterCookieItem extends Item implements PolymerItem {
    public BoosterCookieItem(Settings settings) { super(settings); }
    @Override public Item getPolymerItem(ItemStack stack, ServerPlayerEntity player) { return Items.COOKIE; }
    @Override public Text getName(ItemStack stack) { return Text.literal("Booster Cookie").formatted(Formatting.GOLD); }
}
