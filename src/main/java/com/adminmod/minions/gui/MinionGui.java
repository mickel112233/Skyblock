package com.adminmod.minions.gui;
import com.adminmod.minions.api.MinionRegistry;
import com.adminmod.minions.entity.MinionInstance;
import com.adminmod.minions.AdminMinions;
import eu.pb4.sgui.api.gui.SimpleGui;
import eu.pb4.sgui.api.elements.GuiElement;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import java.util.List;
public class MinionGui extends SimpleGui {
    public MinionGui(ServerPlayerEntity player, MinionInstance instance) {
        super(ScreenHandlerType.GENERIC_9X6, player, false);
        this.setTitle(Text.literal(instance.getType() + " Minion " + instance.getTier()));
        for (int i = 0; i < 54; i++) this.setSlot(i, new ItemStack(Items.GRAY_STAINED_GLASS_PANE));
        this.setSlot(4, createItem(Items.PLAYER_HEAD, "§bMinion Stats"));
        List<ItemStack> inv = instance.getInventory();
        for (int j = 0; j < 15; j++) {
            final int idx = j;
            int slot = 19 + (idx % 5) + (idx / 5) * 9;
            if (idx < inv.size()) {
                this.setSlot(slot, new GuiElement(inv.get(idx), (i, t, a) -> {
                    player.getInventory().insertStack(inv.remove(idx));
                    new MinionGui(player, instance).open();
                }));
            } else { this.setSlot(slot, ItemStack.EMPTY); }
        }
        this.setSlot(48, new GuiElement(createItem(Items.BARRIER, "§cPickup Minion"), (i, t, a) -> {
            MinionRegistry.unregister(instance.getUuid());
            net.minecraft.item.Item mItem = MinionRegistry.getMinionItem(instance.getType());
            player.getInventory().insertStack(new ItemStack(mItem != null ? mItem : Items.PLAYER_HEAD));
            this.close();
        }));
        this.setSlot(49, new GuiElement(createItem(Items.CHEST, "§7Close"), (i, t, a) -> this.close()));
    }
    private ItemStack createItem(net.minecraft.item.Item item, String name) {
        ItemStack stack = new ItemStack(item);
        stack.set(DataComponentTypes.CUSTOM_NAME, Text.literal(name).formatted(Formatting.YELLOW));
        return stack;
    }
}
