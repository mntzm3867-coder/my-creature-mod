package net.mycreatures.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.mycreatures.MyCreaturesMod;
import net.mycreatures.entity.MagmaHoundEntity;

public class MyCreaturesModClient implements ClientModInitializer {
	public static final ModelLayerLocation MAGMA_HOUND_LAYER = new ModelLayerLocation(
			ResourceLocation.fromNamespaceAndPath(MyCreaturesMod.MOD_ID, "magma_hound"), "main");

	@Override
	public void onInitializeClient() {
		EntityModelLayerRegistry.registerModelLayer(MAGMA_HOUND_LAYER, MagmaHoundModel::createBodyLayer);
		EntityRendererRegistry.register(MyCreaturesMod.MAGMA_HOUND, MagmaHoundRenderer::new);

	}
}
