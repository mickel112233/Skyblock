package com.adminmod.minions.gui;

import com.adminmod.minions.api.CollectionService;
import eu.pb4.sgui.api.gui.SimpleGui;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public class SkyblockMenuGui extends SimpleGui {
    public SkyblockMenuGui(ServerPlayerEntity player) {
        super(ScreenHandlerType.GENERIC_9X6, player, false);
        this.setTitle(Text.literal("Skyblock Menu").formatted(Formatting.GREEN));

        this.setSlot(13, createItem(Items.PLAYER_HEAD, "Your Profile", "View your stats"));
        this.setSlot(19, createItem(Items.PAINTING, "Collections", "View your resource progress"));
        this.setSlot(21, createItem(Items.EMERALD, "Trades", "Unlock new items"));
        this.setSlot(23, createItem(Items.GOLD_INGOT, "Shop", "Buy and sell items"));
        this.setSlot(25, createItem(Items.BOOK, "Recipe Book", "View all unlocked recipes"));

        this.setSlot(48, createItem(Items.BEACON, "Island", "Teleport to your island"));
        this.setSlot(49, createItem(Items.BARRIER, "Close", ""));
    }

    private ItemStack createItem(net.minecraft.item.Item item, String name, String... lore) {
        ItemStack stack = new ItemStack(item);
        stack.set(net.minecraft.component.DataComponentTypes.CUSTOM_NAME, Text.literal(name).formatted(Formatting.YELLOW));
        return stack;
    }
}
