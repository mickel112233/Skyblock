package com.adminmod.minions.api;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
public class MiningMinionTask implements MinionTask {
    private final Block targetBlock; private final Item drop;
    public MiningMinionTask(Block targetBlock, Item drop) { this.targetBlock = targetBlock; this.drop = drop; }
    @Override public void tick(ServerWorld world, BlockPos pos, MinionData data) {
        if (pos == null) return;
        BlockPos targetPos = pos.north();
        if (world.getBlockState(targetPos).isAir()) world.setBlockState(targetPos, targetBlock.getDefaultState());
        else if (world.getBlockState(targetPos).isOf(targetBlock)) {
            world.breakBlock(targetPos, false);
            data.getInventory().add(new ItemStack(drop));
        }
    }
}
