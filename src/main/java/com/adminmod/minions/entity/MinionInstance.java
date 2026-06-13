package com.adminmod.minions.entity;
import com.adminmod.minions.api.MinionData;
import com.adminmod.minions.api.MinionTask;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
public class MinionInstance implements MinionData {
    private final UUID uuid; private final String type; private int tier;
    private double actionDelay = 10.0; private int storageSize = 10;
    private List<ItemStack> inventory = new ArrayList<>();
    private final MinionTask task; private int tickCounter = 0;
    public MinionInstance(ServerWorld world, BlockPos pos, String type, int tier, MinionTask task) {
        this.uuid = UUID.randomUUID(); this.type = type; this.tier = tier; this.task = task;
        new MinionEntity(world, pos, type + " Minion " + tier);
    }
    public void tick(ServerWorld world, BlockPos pos) {
        if (++tickCounter >= actionDelay * 20) {
            tickCounter = 0; if (task != null) task.tick(world, pos, this);
        }
    }
    @Override public UUID getUuid() { return uuid; } @Override public String getType() { return type; }
    @Override public int getTier() { return tier; } @Override public UUID getOwner() { return null; }
    @Override public double getActionDelay() { return actionDelay; } @Override public int getStorageSize() { return storageSize; }
    @Override public List<ItemStack> getInventory() { return inventory; } @Override public ItemStack getTool() { return null; }
    @Override public String getSkin() { return null; } @Override public void setTier(int tier) { this.tier = tier; }
    @Override public void setActionDelay(double delay) { this.actionDelay = delay; } @Override public void setStorageSize(int size) { this.storageSize = size; }
}
