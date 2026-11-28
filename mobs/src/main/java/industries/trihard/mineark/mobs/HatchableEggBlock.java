package industries.trihard.mineark.mobs;

import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.block.TurtleEggBlock;
import net.minecraft.world.level.block.state.BlockState;

/** Turtle-egg-style hatch block shared by the new species. */
public final class HatchableEggBlock extends TurtleEggBlock {
    private final Supplier<EntityType<? extends Mob>> hatchlingType;

    public HatchableEggBlock(Properties properties, Supplier<EntityType<? extends Mob>> hatchlingType) {
        super(properties);
        this.hatchlingType = hatchlingType;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (random.nextInt(4) != 0) return;

        int hatch = state.getValue(HATCH);
        if (hatch < MAX_HATCH_LEVEL) {
            level.setBlock(pos, state.setValue(HATCH, hatch + 1), 2);
            return;
        }

        Mob hatchling = hatchlingType.get().create(level, EntitySpawnReason.BREEDING);
        if (hatchling != null) {
            hatchling.setBaby(true);
            hatchling.snapTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5,
                    random.nextFloat() * 360.0f, 0.0f);
            level.addFreshEntity(hatchling);
        }
        level.removeBlock(pos, false);
    }
}
