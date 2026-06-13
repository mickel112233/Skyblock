package com.adminmod.minions.api;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
public class ForagingMinionTask implements MinionTask {
    private final Block logBlock; private final Block saplingBlock;
    public ForagingMinionTask(Block logBlock, Block saplingBlock) { this.logBlock = logBlock; this.saplingBlock = saplingBlock; }
    @Override public void tick(ServerWorld world, BlockPos pos, MinionData data) {
        if (pos == null) return;
        BlockPos targetPos = pos.north();
        if (world.getBlockState(targetPos).isAir()) world.setBlockState(targetPos, saplingBlock.getDefaultState());
        else if (world.getBlockState(targetPos).isOf(logBlock)) {
            for (BlockPos treeBlock : TreeUtils.getTreeBlocks(world, targetPos, logBlock)) {
                world.breakBlock(treeBlock, false);
                data.getInventory().add(new ItemStack(logBlock.asItem()));
            }
        }
    }
}
