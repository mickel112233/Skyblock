package com.adminmod.minions.gui;
import eu.pb4.sgui.api.gui.SimpleGui;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
public class AdminGui extends SimpleGui {
    public AdminGui(ServerPlayerEntity player) {
        super(ScreenHandlerType.GENERIC_9X6, player, false);
        this.setTitle(Text.literal("Admin Control Panel").formatted(Formatting.RED, Formatting.BOLD));
        this.setSlot(10, createItem(Items.CRAFTING_TABLE, "Edit Recipes"));
        this.setSlot(49, createItem(Items.BARRIER, "Close"));
    }
    private ItemStack createItem(net.minecraft.item.Item item, String name) {
        ItemStack stack = new ItemStack(item);
        stack.set(net.minecraft.component.DataComponentTypes.CUSTOM_NAME, Text.literal(name).formatted(Formatting.YELLOW));
        return stack;
    }
}
