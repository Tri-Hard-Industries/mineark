package industries.trihard.mineark.mobs;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

/** Places the species-specific egg from an adult's breeding spot. */
final class DinoEggs {
    private DinoEggs() {}

    static void place(ServerLevel level, BlockPos origin, Block eggBlock, Item eggItem) {
        BlockPos pos = origin;
        for (int i = 0; i < 3 && !level.getBlockState(pos).canBeReplaced(); i++) pos = pos.above();
        if (level.getBlockState(pos).canBeReplaced()) {
            level.setBlock(pos, eggBlock.defaultBlockState(), 3);
        } else {
            Block.popResource(level, pos, new ItemStack(eggItem));
        }
    }
}
