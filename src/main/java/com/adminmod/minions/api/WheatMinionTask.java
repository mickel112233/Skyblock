package com.adminmod.minions.api;
import net.minecraft.block.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
public class WheatMinionTask implements MinionTask {
    @Override public void tick(ServerWorld world, BlockPos pos, MinionData data) {
        if (pos == null) return;
        BlockPos plantPos = pos.north();
        if (world.isAir(plantPos)) world.setBlockState(plantPos, Blocks.WHEAT.getDefaultState());
        else if (world.getBlockState(plantPos).getBlock() == Blocks.WHEAT) {
            world.breakBlock(plantPos, false);
            data.getInventory().add(new ItemStack(Items.WHEAT));
        }
    }
}
