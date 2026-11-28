package industries.trihard.mineark.clean.mixin;

import industries.trihard.mineark.clean.ForbiddenVanillaContent;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunkSection;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = LevelChunkSection.class, remap = false)
public abstract class LevelChunkSectionMixin {
    @Inject(
            method = "setBlockState(IIILnet/minecraft/world/level/block/state/BlockState;Z)Lnet/minecraft/world/level/block/state/BlockState;",
            at = @At("HEAD"),
            cancellable = true,
            remap = false
    )
    private void mineark$removeForbiddenBlocks(
            int x,
            int y,
            int z,
            BlockState requestedState,
            boolean lock,
            CallbackInfoReturnable<BlockState> callback
    ) {
        if (ForbiddenVanillaContent.isDisabledBlock(requestedState.getBlock())) {
            LevelChunkSection section = (LevelChunkSection) (Object) this;
            callback.setReturnValue(section.getBlockState(x, y, z));
        }
    }
}
