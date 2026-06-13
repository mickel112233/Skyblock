package com.adminmod.minions.gui;

import com.adminmod.minions.api.MinionType;
import com.adminmod.minions.api.TierService;
import eu.pb4.sgui.api.gui.SimpleGui;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public class AdminMinionEditorGui extends SimpleGui {
    private final String type;

    public AdminMinionEditorGui(ServerPlayerEntity player, String type) {
        super(ScreenHandlerType.GENERIC_9X6, player, false);
        this.type = type;
        this.setTitle(Text.literal("Editing: " + type));

        this.setSlot(13, createItem(Items.ANVIL, "Add Tier", "Click to add one tier"));
        this.setSlot(15, createItem(Items.PAPER, "Batch Add Tiers", "Enter a number (e.g. 20) to auto-generate"));

        this.setSlot(31, createItem(Items.BARRIER, "Delete Minion Type", "Irreversible!"));
    }

    private ItemStack createItem(net.minecraft.item.Item item, String name, String... lore) {
        ItemStack stack = new ItemStack(item);
        stack.set(net.minecraft.component.DataComponentTypes.CUSTOM_NAME, Text.literal(name).formatted(Formatting.YELLOW));
        return stack;
    }
}
