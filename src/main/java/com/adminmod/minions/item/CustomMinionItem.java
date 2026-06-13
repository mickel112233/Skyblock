package com.adminmod.minions.item;
import eu.pb4.polymer.core.api.item.PolymerItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import eu.pb4.polymer.core.api.utils.PacketContext;
public class CustomMinionItem extends Item implements PolymerItem {
    private final String type; private final int tier;
    public CustomMinionItem(Settings settings, String type, int tier) { super(settings); this.type = type; this.tier = tier; }
    @Override public Item getPolymerItem(ItemStack itemStack, PacketContext context) { return Items.PLAYER_HEAD; }
    @Override public Text getName(ItemStack stack) { return Text.literal(type + " Minion " + tier); }
}
