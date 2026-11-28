package industries.trihard.mineark.mobs;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.TurtleEggBlock;
import net.minecraft.world.level.block.state.BlockState;

/** Turtle-egg-style fragile block that hatches into a baby Dilophosaurus. */
public final class DiloEggBlock extends TurtleEggBlock {
    public DiloEggBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        // Prototype incubation is quicker than a turtle egg while retaining its crack stages.
        if (random.nextInt(4) != 0) {
            return;
        }

        int hatchStage = state.getValue(HATCH);
        if (hatchStage < MAX_HATCH_LEVEL) {
            level.setBlock(pos, state.setValue(HATCH, hatchStage + 1), 2);
            return;
        }

        DilophosaurusEntity hatchling = MobsMod.DILO.create(level, EntitySpawnReason.BREEDING);
        if (hatchling != null) {
            hatchling.setBaby(true);
            hatchling.snapTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5,
                    random.nextFloat() * 360.0f, 0.0f);
            level.addFreshEntity(hatchling);
        }
        level.removeBlock(pos, false);
    }
}
