package industries.trihard.mineark.clean.mixin;

import industries.trihard.mineark.clean.ForbiddenVanillaContent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = SpawnEggItem.class, remap = false)
public abstract class SpawnEggItemMixin {
    @Inject(method = "useOn", at = @At("HEAD"), cancellable = true, remap = false)
    private void mineark$disableVanillaSpawnEggOnBlock(
            UseOnContext context,
            CallbackInfoReturnable<InteractionResult> callback
    ) {
        if (ForbiddenVanillaContent.isVanillaSpawnEgg((SpawnEggItem) (Object) this)) {
            callback.setReturnValue(InteractionResult.FAIL);
        }
    }

    @Inject(method = "use", at = @At("HEAD"), cancellable = true, remap = false)
    private void mineark$disableVanillaSpawnEgg(
            Level level,
            Player player,
            InteractionHand hand,
            CallbackInfoReturnable<InteractionResult> callback
    ) {
        if (ForbiddenVanillaContent.isVanillaSpawnEgg((SpawnEggItem) (Object) this)) {
            callback.setReturnValue(InteractionResult.FAIL);
        }
    }
}
