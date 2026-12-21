package net.mycreatures.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.mycreatures.entity.MagmaHoundEntity;

public class MagmaHoundRenderer extends MobRenderer<MagmaHoundEntity, MagmaHoundModel> {
	private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("my_creatures", "textures/entity/magma_hound.png");

	public MagmaHoundRenderer(EntityRendererProvider.Context context) {
		super(context, new MagmaHoundModel(context.bakeLayer(MyCreaturesModClient.MAGMA_HOUND_LAYER)), 1.29F);
	}

	@Override
	public ResourceLocation getTextureLocation(MagmaHoundEntity entity) {
		return TEXTURE;
	}
}
