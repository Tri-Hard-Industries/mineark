package industries.trihard.mineark.clean.mixin;

import industries.trihard.mineark.clean.ForbiddenVanillaContent;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = BlockItem.class, remap = false)
public abstract class BlockItemMixin {
    @Inject(method = "place", at = @At("HEAD"), cancellable = true, remap = false)
    private void mineark$blockForbiddenContent(
            BlockPlaceContext context,
            CallbackInfoReturnable<InteractionResult> callback
    ) {
        BlockItem blockItem = (BlockItem) (Object) this;
        if (ForbiddenVanillaContent.isDisabledBlock(blockItem.getBlock())) {
            callback.setReturnValue(InteractionResult.FAIL);
        }
    }
}
