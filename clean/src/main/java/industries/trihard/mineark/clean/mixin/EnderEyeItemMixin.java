package industries.trihard.mineark.clean.mixin;

import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.EnderEyeItem;
import net.minecraft.world.item.context.UseOnContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = EnderEyeItem.class, remap = false)
public abstract class EnderEyeItemMixin {
    @Inject(method = "useOn", at = @At("HEAD"), cancellable = true, remap = false)
    private void mineark$preventEndPortalFrameActivation(
            UseOnContext context,
            CallbackInfoReturnable<InteractionResult> callback
    ) {
        callback.setReturnValue(InteractionResult.FAIL);
    }
}
