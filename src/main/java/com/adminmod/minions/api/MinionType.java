package com.adminmod.minions.api;
import net.minecraft.block.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import java.util.HashMap;
import java.util.Map;
public class MinionType {
    public static final Map<String, MinionType> REGISTRY = new HashMap<>();
    private final String id; private final Item resource; private final MinionTask task;
    public MinionType(String id, Item resource, MinionTask task) { this.id = id; this.resource = resource; this.task = task; }
    public String getId() { return id; } public Item getResource() { return resource; } public MinionTask getTask() { return task; }
    public static void register(MinionType type) { REGISTRY.put(type.getId(), type); }
    static {
        register(new MinionType("Wheat", Items.WHEAT, new WheatMinionTask()));
        register(new MinionType("Cobblestone", Items.COBBLESTONE, new MiningMinionTask(Blocks.COBBLESTONE, Items.COBBLESTONE)));
        register(new MinionType("Oak", Items.OAK_LOG, new ForagingMinionTask(Blocks.OAK_LOG, Blocks.OAK_SAPLING)));
    }
}
