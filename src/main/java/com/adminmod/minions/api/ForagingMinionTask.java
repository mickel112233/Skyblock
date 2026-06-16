package com.adminmod.minions.api;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
public class ForagingMinionTask extends BaseMinionTask {
    private final Block log; private final Block sapling;
    public ForagingMinionTask(Block l, Block s) { log = l; sapling = s; }
    @Override public void tick(ServerWorld world, BlockPos pos, MinionData data) {
        BlockPos tPos = pos.north();
        if (world.getBlockState(tPos).isAir()) world.setBlockState(tPos, sapling.getDefaultState());
        else if (world.getBlockState(tPos).isOf(log)) {
            for (BlockPos b : TreeUtils.getTreeBlocks(world, tPos, log)) {
                world.breakBlock(b, false);
                addItemToStorage(data, new ItemStack(log.asItem()));
                CollectionService.addProgress(data.getOwner(), data.getType(), 1);
                data.addResourcesCollected(1);
            }
        }
    }
}
