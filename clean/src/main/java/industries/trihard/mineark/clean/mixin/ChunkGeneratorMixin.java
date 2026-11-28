package industries.trihard.mineark.clean.mixin;

import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.level.biome.Climate;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ChunkGenerator.class, remap = false)
public abstract class ChunkGeneratorMixin {
    @Inject(method = "tryGenerateStructure", at = @At("HEAD"), cancellable = true, remap = false)
    private void mineark$skipVanillaOverworldStructures(
            StructureSet.StructureSelectionEntry structure,
            StructureManager structureManager,
            RegistryAccess registryAccess,
            RandomState randomState,
            StructureTemplateManager templateManager,
            long seed,
            ChunkAccess chunk,
            ChunkPos chunkPos,
            ResourceKey<Level> dimension,
            Climate.Sampler sampler,
            CallbackInfoReturnable<Boolean> callback
    ) {
        boolean isOverworld = dimension.equals(Level.OVERWORLD);
        boolean isVanillaStructure = structure.structure().unwrapKey()
                .map(key -> key.identifier().getNamespace().equals("minecraft"))
                .orElse(false);

        if (isOverworld && isVanillaStructure) {
            callback.setReturnValue(false);
        }
    }
}
