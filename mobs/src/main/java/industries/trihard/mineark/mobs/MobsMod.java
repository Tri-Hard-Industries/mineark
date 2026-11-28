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
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.levelgen.Heightmap;

public final class MobsMod implements ModInitializer {
    public static final String MOD_ID = "mineark_mobs";
    public static EntityType<TriceratopsEntity> TRICERATOPS;
    public static Item TRICERATOPS_SPAWN_EGG;

    @Override
    public void onInitialize() {
        Identifier triceratopsId = Identifier.fromNamespaceAndPath(MOD_ID, "triceratops");
        ResourceKey<EntityType<?>> entityKey = ResourceKey.create(Registries.ENTITY_TYPE, triceratopsId);
        TRICERATOPS = Registry.register(
                BuiltInRegistries.ENTITY_TYPE,
                entityKey,
                EntityType.Builder.of(TriceratopsEntity::new, MobCategory.CREATURE)
                        .sized(1.55f, 2.25f)
                        .build(entityKey)
        );

        Identifier eggId = Identifier.fromNamespaceAndPath(MOD_ID, "triceratops_spawn_egg");
        ResourceKey<Item> eggKey = ResourceKey.create(Registries.ITEM, eggId);
        TRICERATOPS_SPAWN_EGG = Registry.register(
                BuiltInRegistries.ITEM,
                eggKey,
                new SpawnEggItem(new Item.Properties().setId(eggKey).spawnEgg(TRICERATOPS))
        );

        FabricDefaultAttributeRegistry.register(TRICERATOPS, TriceratopsEntity.createAttributes());
        SpawnPlacements.register(
                TRICERATOPS,
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Animal::checkAnimalSpawnRules
        );
        BiomeModifications.addSpawn(
                BiomeSelectors.foundInOverworld(),
                MobCategory.CREATURE,
                TRICERATOPS,
                3,
                1,
                2
        );

        CreativeModeTabEvents.modifyOutputEvent(net.minecraft.world.item.CreativeModeTabs.SPAWN_EGGS)
                .register(output -> output.accept(TRICERATOPS_SPAWN_EGG));
    }
}
