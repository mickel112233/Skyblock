package com.adminmod.minions.api;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
public interface MinionTask {
    void tick(ServerWorld world, BlockPos pos, MinionData data);
}
