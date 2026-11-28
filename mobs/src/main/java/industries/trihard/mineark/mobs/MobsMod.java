package industries.trihard.mineark.mobs;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.chicken.Chicken;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.levelgen.Heightmap;

public final class MobsMod implements ModInitializer {
    public static final String MOD_ID = "mineark_mobs";
    public static EntityType<DodoEntity> DODO;
    public static Item DODO_SPAWN_EGG;

    @Override
    public void onInitialize() {
        Identifier dodoId = Identifier.fromNamespaceAndPath(MOD_ID, "dodo");
        ResourceKey<EntityType<?>> dodoKey = ResourceKey.create(Registries.ENTITY_TYPE, dodoId);
        DODO = Registry.register(
                BuiltInRegistries.ENTITY_TYPE,
                dodoKey,
                EntityType.Builder.of(DodoEntity::new, MobCategory.CREATURE)
                        .sized(1.6f, 1.63f)
                        .build(dodoKey)
        );

        Identifier eggId = Identifier.fromNamespaceAndPath(MOD_ID, "dodo_spawn_egg");
        ResourceKey<Item> eggKey = ResourceKey.create(Registries.ITEM, eggId);
        DODO_SPAWN_EGG = Registry.register(
                BuiltInRegistries.ITEM,
                eggKey,
                new SpawnEggItem(new Item.Properties().setId(eggKey).spawnEgg(DODO))
        );

        FabricDefaultAttributeRegistry.register(DODO, Chicken.createAttributes());
        SpawnPlacements.register(
                DODO,
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Animal::checkAnimalSpawnRules
        );
        BiomeModifications.addSpawn(
                BiomeSelectors.foundInOverworld(),
                MobCategory.CREATURE,
                DODO,
                8,
                2,
                4
        );

        CreativeModeTabEvents.modifyOutputEvent(net.minecraft.world.item.CreativeModeTabs.SPAWN_EGGS)
                .register(output -> output.accept(DODO_SPAWN_EGG));
    }
}
