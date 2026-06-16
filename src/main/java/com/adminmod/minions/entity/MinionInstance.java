package com.adminmod.minions.entity;
import com.adminmod.minions.api.*;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import java.util.*;
public class MinionInstance implements MinionData {
    private final UUID uuid; private final String type; private final BlockPos pos;
    private int tier; private final UUID owner; private double actionDelay;
    private int storageSize; private final List<ItemStack> inventory = new ArrayList<>();
    private final List<ItemStack> upgrades = new ArrayList<>();
    private ItemStack fuel = ItemStack.EMPTY; private long resourcesCollected = 0;
    private final MinionTask task; private int tickCounter = 0;
    private MinionEntity entity;
    public MinionInstance(ServerWorld world, BlockPos pos, String type, int tier, UUID owner, UUID uuid) {
        this.uuid = uuid != null ? uuid : UUID.randomUUID();
        this.pos = pos; this.type = type; this.tier = tier; this.owner = owner;
        this.task = MinionType.REGISTRY.containsKey(type) ? MinionType.REGISTRY.get(type).getTask() : null;
        updateStats();
        if (world != null) this.entity = new MinionEntity(world, pos, this);
    }
    private void updateStats() {
        this.actionDelay = Math.max(1.0, 20.0 - (tier * 1.5));
        this.storageSize = 4 + (tier * 2);
    }
    public void tick(ServerWorld world) {
        if (world.isChunkLoaded(pos)) {
            if (++tickCounter >= actionDelay * 20) {
                tickCounter = 0; if (task != null) task.tick(world, pos, this);
            }
        }
    }
    public void remove() { if (entity != null) entity.remove(); }
    @Override public UUID getUuid() { return uuid; } @Override public String getType() { return type; }
    @Override public int getTier() { return tier; } @Override public UUID getOwner() { return owner; }
    @Override public double getActionDelay() { return actionDelay; } @Override public int getStorageSize() { return storageSize; }
    @Override public List<ItemStack> getInventory() { return inventory; } @Override public BlockPos getPos() { return pos; }
    @Override public List<ItemStack> getUpgrades() { return upgrades; } @Override public ItemStack getFuel() { return fuel; }
    @Override public long getResourcesCollected() { return resourcesCollected; }
    @Override public void setTier(int tier) { this.tier = tier; updateStats(); }
    @Override public void setActionDelay(double delay) { this.actionDelay = delay; }
    @Override public void setStorageSize(int size) { this.storageSize = size; }
    @Override public void addResourcesCollected(long amount) { this.resourcesCollected += amount; }
}
