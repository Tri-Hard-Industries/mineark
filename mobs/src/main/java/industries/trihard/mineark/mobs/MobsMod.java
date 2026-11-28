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
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.levelgen.Heightmap;

public final class MobsMod implements ModInitializer {
    public static final String MOD_ID = "mineark_mobs";
    public static EntityType<DodoEntity> DODO;
    public static Item DODO_SPAWN_EGG;
    public static EntityType<DilophosaurusEntity> DILO;
    public static EntityType<DiloSpit> DILO_SPIT;
    public static Item DILO_SPAWN_EGG;
    public static Block DILO_EGG_BLOCK;
    public static Item DILO_EGG_ITEM;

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

        Identifier diloId = Identifier.fromNamespaceAndPath(MOD_ID, "dilo");
        ResourceKey<EntityType<?>> diloKey = ResourceKey.create(Registries.ENTITY_TYPE, diloId);
        DILO = Registry.register(
                BuiltInRegistries.ENTITY_TYPE,
                diloKey,
                EntityType.Builder.of(DilophosaurusEntity::new, MobCategory.CREATURE)
                        .sized(0.95f, 1.25f)
                        .build(diloKey)
        );

        Identifier spitId = Identifier.fromNamespaceAndPath(MOD_ID, "dilo_spit");
        ResourceKey<EntityType<?>> spitKey = ResourceKey.create(Registries.ENTITY_TYPE, spitId);
        DILO_SPIT = Registry.register(
                BuiltInRegistries.ENTITY_TYPE,
                spitKey,
                EntityType.Builder.of(DiloSpit::new, MobCategory.MISC)
                        .sized(0.25f, 0.25f)
                        .clientTrackingRange(4)
                        .updateInterval(10)
                        .build(spitKey)
        );

        Identifier diloEggBlockId = Identifier.fromNamespaceAndPath(MOD_ID, "dilo_egg");
        ResourceKey<Block> diloEggBlockKey = ResourceKey.create(Registries.BLOCK, diloEggBlockId);
        DILO_EGG_BLOCK = Registry.register(
                BuiltInRegistries.BLOCK,
                diloEggBlockKey,
                new DiloEggBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TURTLE_EGG).setId(diloEggBlockKey))
        );

        Identifier eggId = Identifier.fromNamespaceAndPath(MOD_ID, "dodo_spawn_egg");
        ResourceKey<Item> eggKey = ResourceKey.create(Registries.ITEM, eggId);
        DODO_SPAWN_EGG = Registry.register(
                BuiltInRegistries.ITEM,
                eggKey,
                new SpawnEggItem(new Item.Properties().setId(eggKey).spawnEgg(DODO))
        );

        Identifier diloEggId = Identifier.fromNamespaceAndPath(MOD_ID, "dilo_egg");
        ResourceKey<Item> diloEggItemKey = ResourceKey.create(Registries.ITEM, diloEggId);
        DILO_EGG_ITEM = Registry.register(
                BuiltInRegistries.ITEM,
                diloEggItemKey,
                new BlockItem(DILO_EGG_BLOCK, new Item.Properties().setId(diloEggItemKey))
        );

        Identifier diloSpawnEggId = Identifier.fromNamespaceAndPath(MOD_ID, "dilo_spawn_egg");
        ResourceKey<Item> diloSpawnEggKey = ResourceKey.create(Registries.ITEM, diloSpawnEggId);
        DILO_SPAWN_EGG = Registry.register(
                BuiltInRegistries.ITEM,
                diloSpawnEggKey,
                new SpawnEggItem(new Item.Properties().setId(diloSpawnEggKey).spawnEgg(DILO))
        );

        FabricDefaultAttributeRegistry.register(DODO, Chicken.createAttributes());
        FabricDefaultAttributeRegistry.register(DILO, DilophosaurusEntity.createAttributes());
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
        SpawnPlacements.register(
                DILO,
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Animal::checkAnimalSpawnRules
        );
        BiomeModifications.addSpawn(
                BiomeSelectors.foundInOverworld(),
                MobCategory.CREATURE,
                DILO,
                2,
                1,
                1
        );

        CreativeModeTabEvents.modifyOutputEvent(net.minecraft.world.item.CreativeModeTabs.SPAWN_EGGS)
                .register(output -> {
                    output.accept(DODO_SPAWN_EGG);
                    output.accept(DILO_SPAWN_EGG);
                });
        CreativeModeTabEvents.modifyOutputEvent(net.minecraft.world.item.CreativeModeTabs.NATURAL_BLOCKS)
                .register(output -> output.accept(DILO_EGG_ITEM));
    }
}
