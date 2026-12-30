package hopmir.netherreborn;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.Heightmap;

public class NetherRebornMobs implements ModInitializer {
    public static final String ID = "nether_reborn_mobs";

    public static final EntityType<CrystalGolemEntity> CRYSTAL_GOLEM = Registry.register(Registries.ENTITY_TYPE, id("crystal_golem"),
            FabricEntityTypeBuilder.createMob()
                    .spawnGroup(SpawnGroup.MONSTER)
                    .entityFactory(CrystalGolemEntity::new)
                    .dimensions(EntityDimensions.fixed(1.4F, 2.5F))
                    .fireImmune()
                    .defaultAttributes(CrystalGolemEntity::createGolemAttributes)
                    .spawnRestriction(SpawnRestriction.Location.ON_GROUND, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,
                            HostileEntity::canSpawnIgnoreLightLevel)
                    .build());

    public static final EntityType<ShardEntity> SHARD = Registry.register(Registries.ENTITY_TYPE, id("crystal_shard"),
            FabricEntityTypeBuilder.<ShardEntity>create(SpawnGroup.MISC, ShardEntity::new)
                    .dimensions(EntityDimensions.fixed(0.3F, 0.3F))
                    .trackRangeBlocks(64)
                    .trackedUpdateRate(10)
                    .build());

    public static final Item GOLEM_EGG = Registry.register(Registries.ITEM, id("crystal_golem_spawn_egg"),
            new SpawnEggItem(CRYSTAL_GOLEM, 0x4a4658, 0xc88cff, new Item.Settings()));

    public static Identifier id(String path) {
        return new Identifier(ID, path);
    }

    @Override
    public void onInitialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.SPAWN_EGGS).register(entries -> entries.add(GOLEM_EGG));
        // биом из основного мода NETHER: REBORN
        BiomeModifications.addSpawn(
                BiomeSelectors.includeByKey(RegistryKey.of(RegistryKeys.BIOME, new Identifier("nether_reborn", "crystal_wastes"))),
                SpawnGroup.MONSTER, CRYSTAL_GOLEM, 30, 1, 1);
    }
}
