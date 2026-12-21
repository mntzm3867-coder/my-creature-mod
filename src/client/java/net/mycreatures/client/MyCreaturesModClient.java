package net.mycreatures.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.mycreatures.MyCreaturesMod;
import net.mycreatures.entity.C5Bird9Entity;

public class MyCreaturesModClient implements ClientModInitializer {
	public static final ModelLayerLocation C5_BIRD_9_LAYER = new ModelLayerLocation(
			ResourceLocation.fromNamespaceAndPath(MyCreaturesMod.MOD_ID, "c5_bird_9"), "main");

	@Override
	public void onInitializeClient() {
		EntityModelLayerRegistry.registerModelLayer(C5_BIRD_9_LAYER, C5Bird9Model::createBodyLayer);
		EntityRendererRegistry.register(MyCreaturesMod.C5_BIRD_9, C5Bird9Renderer::new);

	}
}
