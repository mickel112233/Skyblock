package com.adminmod.minions.api;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import java.util.UUID;
import java.util.List;
public interface MinionData {
    UUID getUuid(); String getType(); int getTier(); UUID getOwner();
    double getActionDelay(); int getStorageSize(); List<ItemStack> getInventory();
    ItemStack getTool(); String getSkin();
    void setTier(int tier); void setActionDelay(double delay); void setStorageSize(int size);
}
