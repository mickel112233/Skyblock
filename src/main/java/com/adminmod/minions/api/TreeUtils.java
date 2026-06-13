package com.adminmod.minions.api;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import java.util.ArrayList;
import java.util.List;

public class TreeUtils {
    public static List<BlockPos> getTreeBlocks(ServerWorld world, BlockPos start, Block logBlock) {
        List<BlockPos> blocks = new ArrayList<>();
        List<BlockPos> toCheck = new ArrayList<>();
        toCheck.add(start);

        while (!toCheck.isEmpty() && blocks.size() < 100) {
            BlockPos current = toCheck.remove(0);
            if (world.getBlockState(current).isOf(logBlock) && !blocks.contains(current)) {
                blocks.add(current);
                toCheck.add(current.up());
                toCheck.add(current.north());
                toCheck.add(current.south());
                toCheck.add(current.east());
                toCheck.add(current.west());
            }
        }
        return blocks;
    }
}
