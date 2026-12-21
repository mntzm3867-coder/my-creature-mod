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
import net.mycreatures.entity.C5Bird9Entity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MyCreaturesMod implements ModInitializer {
	public static final String MOD_ID = "my_creatures";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final EntityType<C5Bird9Entity> C5_BIRD_9 = Registry.register(BuiltInRegistries.ENTITY_TYPE,
			ResourceLocation.fromNamespaceAndPath(MOD_ID, "c5_bird_9"),
			EntityType.Builder.of(C5Bird9Entity::new, MobCategory.CREATURE)
					.sized(0.79F, 1.19F)
					.build("c5_bird_9"));

	public static final Item C5_BIRD_9_SPAWN_EGG = Registry.register(BuiltInRegistries.ITEM,
			ResourceLocation.fromNamespaceAndPath(MOD_ID, "c5_bird_9_spawn_egg"),
			new SpawnEggItem(C5_BIRD_9, 0x8B0000, 0xFFD700, new Item.Properties()));

	@Override
	public void onInitialize() {
		AttributeSupplier.Builder attrs = net.minecraft.world.entity.animal.armadillo.Armadillo.createAttributes()
				.add(Attributes.MAX_HEALTH, 17D)
				.add(Attributes.MOVEMENT_SPEED, 0.45D)
				.add(Attributes.ATTACK_DAMAGE, 4D)
				.add(Attributes.SCALE, 1D);
		FabricDefaultAttributeRegistry.register(C5_BIRD_9, attrs);

		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.SPAWN_EGGS).register(entries -> {
			entries.accept(C5_BIRD_9_SPAWN_EGG);
		});

		LOGGER.info("my_creatures: c5_bird_9 registered for MC 1.21.1");
	}
}
