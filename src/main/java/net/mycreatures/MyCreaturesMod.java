package net.mycreatures;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.armadillo.Armadillo;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.mycreatures.entity.MyCreatureEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.entity.SpawnPlacements;

/**
 * قواعد الظهور المولّدة — فحص إضاءة/ارتفاع/ليل + تسجيل في البيومات.
 */
class GenSpawnRules {
	static boolean checkSpawnRules(EntityType<? extends MyCreatureEntity> type, net.minecraft.world.level.ServerLevelAccessor level,
			net.minecraft.world.entity.MobSpawnType reason, net.minecraft.core.BlockPos pos, net.minecraft.util.RandomSource random) {
		int blockLight = level.getBrightness(net.minecraft.world.level.LightLayer.BLOCK, pos);
		int skyLight = level.getBrightness(net.minecraft.world.level.LightLayer.SKY, pos) - level.getSkyDarken();
		int effLight = Math.max(blockLight, skyLight);
		boolean light = effLight >= 0 && effLight <= 7;
		boolean height = pos.getY() >= 0 && pos.getY() <= 255;
		boolean night = level.getDayTime() % 24000L > 13000L && level.getDayTime() % 24000L < 23000L;
		boolean time = false == night;
		return light && height && time && net.minecraft.world.entity.Mob.checkMobSpawnRules(type, level, reason, pos, random);
	}
}

public class MyCreaturesMod implements ModInitializer {
	public static final String MOD_ID = "my_creatures";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final EntityType<MyCreatureEntity> MY_CREATURE = Registry.register(BuiltInRegistries.ENTITY_TYPE,
			ResourceLocation.fromNamespaceAndPath(MOD_ID, "my_creature"),
			EntityType.Builder.of(MyCreatureEntity::new, MobCategory.CREATURE)
					.sized(2.25F, 4.88F)
					.build("my_creature"));

	public static final Item MY_CREATURE_SPAWN_EGG = Registry.register(BuiltInRegistries.ITEM,
			ResourceLocation.fromNamespaceAndPath(MOD_ID, "my_creature_spawn_egg"),
			new SpawnEggItem(MY_CREATURE, 0x000000, 0xFF0000, new Item.Properties()));

	@Override
	public void onInitialize() {
		AttributeSupplier.Builder attrs = net.minecraft.world.entity.animal.armadillo.Armadillo.createAttributes()
				.add(Attributes.MAX_HEALTH, 285D)
				.add(Attributes.MOVEMENT_SPEED, 0.16D)
				.add(Attributes.ATTACK_DAMAGE, 12.5D)
				.add(Attributes.SCALE, 2D);
		FabricDefaultAttributeRegistry.register(MY_CREATURE, attrs);

		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.SPAWN_EGGS).register(entries -> {
			entries.accept(MY_CREATURE_SPAWN_EGG);
		});
		// تسجيل الظهور الطبيعي المولّد
		SpawnPlacements.register(MyCreaturesMod.MY_CREATURE,
			SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
			GenSpawnRules::checkSpawnRules);
		BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), MobCategory.CREATURE,
			MyCreaturesMod.MY_CREATURE, 100,
			1, 3);
		LOGGER.info("my_creatures: my_creature registered for MC 1.21.1");
	}
}
