package com.adminmod.minions.item;
import com.adminmod.minions.api.MinionRegistry;
import com.adminmod.minions.entity.MinionInstance;
import eu.pb4.polymer.core.api.item.PolymerItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.item.Items;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
public class CustomMinionItem extends Item implements PolymerItem {
    private final String type; private final int tier;
    public CustomMinionItem(Settings settings, String type, int tier) { super(settings); this.type = type; this.tier = tier; }
    @Override public ActionResult useOnBlock(ItemUsageContext context) {
        if (context.getWorld().isClient) return ActionResult.SUCCESS;
        BlockPos pos = context.getBlockPos().offset(context.getSide());
        if (context.getWorld().isAir(pos)) {
            MinionInstance m = new MinionInstance((ServerWorld)context.getWorld(), pos, type, tier, context.getPlayer().getUuid(), null);
            MinionRegistry.register(m);
            context.getStack().decrement(1);
            return ActionResult.SUCCESS;
        }
        return ActionResult.FAIL;
    }
    @Override public Item getPolymerItem(ItemStack s, ServerPlayerEntity p) { return Items.PLAYER_HEAD; }
    @Override public Text getName(ItemStack stack) { return Text.literal("§e" + type + " Minion " + tier); }
}
