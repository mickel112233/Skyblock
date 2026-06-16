package com.adminmod.minions.api;
import com.adminmod.minions.entity.MinionInstance;
import net.minecraft.item.Item;
import net.minecraft.server.world.ServerWorld;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
public class MinionRegistry {
    private static final Map<UUID, MinionInstance> ACTIVE_MINIONS = new ConcurrentHashMap<>();
    private static final Map<String, Item> MINION_ITEMS = new HashMap<>();
    public static void register(MinionInstance instance) { ACTIVE_MINIONS.put(instance.getUuid(), instance); }
    public static void unregister(UUID uuid) {
        MinionInstance instance = ACTIVE_MINIONS.remove(uuid);
        if (instance != null) instance.remove();
    }
    public static Map<UUID, MinionInstance> getAll() { return ACTIVE_MINIONS; }
    public static void tickAll(ServerWorld world) {
        ACTIVE_MINIONS.values().forEach(m -> m.tick(world));
    }
    public static void registerMinionItem(String type, Item item) { MINION_ITEMS.put(type, item); }
    public static Item getMinionItem(String type) { return MINION_ITEMS.get(type); }
}
