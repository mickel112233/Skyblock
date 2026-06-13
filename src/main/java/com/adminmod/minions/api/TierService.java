package com.adminmod.minions.api;

import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import java.util.ArrayList;
import java.util.List;

public class TierService {
    public static List<MinionTier> generateTiers(String type, int count) {
        List<MinionTier> tiers = new ArrayList<>();
        MinionType minionType = MinionType.REGISTRY.get(type);
        if (minionType == null) return tiers;

        for (int i = 1; i <= count; i++) {
            double delay = Math.max(2.0, 20.0 - (i * 0.8)); // Speed increases
            int storage = 2 + (i * 2); // 2 more spaces per tier

            ItemStack cost;
            if (i == 1) {
                cost = new ItemStack(minionType.getResource(), 8);
            } else if (i <= 10) {
                cost = new ItemStack(minionType.getResource(), 64);
            } else {
                // Highly compressed logic
                cost = new ItemStack(Items.DIAMOND_BLOCK, 16 * (i - 10));
            }
            tiers.add(new MinionTier(i, delay, storage, cost));
        }
        return tiers;
    }

    public record MinionTier(int tier, double actionDelay, int storageSize, ItemStack upgradeCost) {}
}
