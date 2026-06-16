package com.adminmod.minions.api;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
public class MiningMinionTask extends BaseMinionTask {
    private final Block target; private final Item drop;
    public MiningMinionTask(Block t, Item d) { target = t; drop = d; }
    @Override public void tick(ServerWorld world, BlockPos pos, MinionData data) {
        BlockPos tPos = pos.north();
        if (world.getBlockState(tPos).isAir()) world.setBlockState(tPos, target.getDefaultState());
        else if (world.getBlockState(tPos).isOf(target)) {
            world.breakBlock(tPos, false);
            addItemToStorage(data, new ItemStack(drop));
            CollectionService.addProgress(data.getOwner(), data.getType(), 1);
            data.addResourcesCollected(1);
        }
    }
}
