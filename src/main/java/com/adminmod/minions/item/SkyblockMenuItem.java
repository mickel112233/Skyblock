package com.adminmod.minions.item;
import com.adminmod.minions.gui.SkyblockMenuGui;
import eu.pb4.polymer.core.api.item.PolymerItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class SkyblockMenuItem extends Item implements PolymerItem {
    public SkyblockMenuItem(Settings settings) { super(settings); }
    @Override public TypedActionResult<ItemStack> use(World world, net.minecraft.entity.player.PlayerEntity user, Hand hand) {
        if (!world.isClient && user instanceof ServerPlayerEntity player) {
            new SkyblockMenuGui(player).open();
        }
        return TypedActionResult.success(user.getStackInHand(hand));
    }
    @Override public Item getPolymerItem(ItemStack stack, ServerPlayerEntity player) { return Items.NETHER_STAR; }
}
