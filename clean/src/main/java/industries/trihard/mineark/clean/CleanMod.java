package industries.trihard.mineark.clean;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;

public final class CleanMod implements ModInitializer {
    @Override
    public void onInitialize() {
        ForbiddenVanillaContent.initialize();

        CreativeModeTabEvents.MODIFY_OUTPUT_ALL.register((tab, output) -> {
            output.getDisplayStacks().removeIf(CleanMod::isDisabledCreativeItem);
            output.getSearchTabStacks().removeIf(CleanMod::isDisabledCreativeItem);
        });

        ServerChunkEvents.CHUNK_LOAD.register((world, chunk, newlyGenerated) ->
                ForbiddenVanillaContent.removeDisabledBlocksFromChunk(chunk));

        ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
            if (CleanRules.isVanillaMob(entity)) {
                entity.discard();
            } else if (entity instanceof ItemEntity itemEntity
                    && ForbiddenVanillaContent.isDisabledItem(itemEntity.getItem().getItem())) {
                entity.discard();
            }
        });
    }

    private static boolean isDisabledCreativeItem(ItemStack stack) {
        return ForbiddenVanillaContent.isDisabledItem(stack.getItem());
    }
}
