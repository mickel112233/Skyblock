package com.adminmod.minions.api;
import net.minecraft.block.Block;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import java.util.*;
public class TreeUtils {
    public static List<BlockPos> getTreeBlocks(ServerWorld world, BlockPos start, Block logBlock) {
        List<BlockPos> blocks = new ArrayList<>();
        Queue<BlockPos> toCheck = new LinkedList<>();
        toCheck.add(start);
        while (!toCheck.isEmpty() && blocks.size() < 100) {
            BlockPos current = toCheck.poll();
            if (world.getBlockState(current).isOf(logBlock) && !blocks.contains(current)) {
                blocks.add(current);
                for (BlockPos p : new BlockPos[]{current.up(), current.north(), current.south(), current.east(), current.west()}) {
                    toCheck.add(p);
                }
            }
        }
        return blocks;
    }
}
