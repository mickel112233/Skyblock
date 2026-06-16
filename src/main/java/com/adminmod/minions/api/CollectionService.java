package com.adminmod.minions.api;
import java.util.*;
public class CollectionService {
    private static final Map<UUID, Map<String, Long>> PLAYER_COLLECTIONS = new HashMap<>();
    public static void addProgress(UUID player, String type, long amount) {
        if (player == null) return;
        PLAYER_COLLECTIONS.computeIfAbsent(player, k -> new HashMap<>()).merge(type, amount, Long::sum);
    }
    public static long getProgress(UUID player, String type) {
        if (player == null) return 0;
        return PLAYER_COLLECTIONS.getOrDefault(player, new HashMap<>()).getOrDefault(type, 0L);
    }
}
