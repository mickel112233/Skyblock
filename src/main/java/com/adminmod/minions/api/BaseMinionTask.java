package com.adminmod.minions.api;
import net.minecraft.item.ItemStack;
import java.util.List;
public abstract class BaseMinionTask implements MinionTask {
    protected void addItemToStorage(MinionData data, ItemStack stack) {
        List<ItemStack> inv = data.getInventory();
        for (ItemStack item : inv) {
            if (ItemStack.areItemsEqual(item, stack)) {
                int add = Math.min(stack.getCount(), item.getMaxCount() - item.getCount());
                item.increment(add); stack.decrement(add);
            }
        }
        if (!stack.isEmpty() && inv.size() < data.getStorageSize()) inv.add(stack);
    }
}
