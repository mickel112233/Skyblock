package com.adminmod.minions.api;
import com.adminmod.minions.entity.MinionInstance;
import net.minecraft.util.math.BlockPos;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
public class MinionRegistry {
    private static final Map<UUID, MinionInstance> ACTIVE_MINIONS = new HashMap<>();
    private static final Map<BlockPos, UUID> POS_TO_UUID = new HashMap<>();
    public static void register(BlockPos pos, MinionInstance instance) {
        ACTIVE_MINIONS.put(instance.getUuid(), instance);
        if (pos != null) POS_TO_UUID.put(pos, instance.getUuid());
    }
    public static Map<UUID, MinionInstance> getAll() { return ACTIVE_MINIONS; }
}
