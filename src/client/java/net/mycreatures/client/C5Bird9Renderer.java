package net.mycreatures.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.mycreatures.entity.C5Bird9Entity;

public class C5Bird9Renderer extends MobRenderer<C5Bird9Entity, C5Bird9Model> {
	private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("my_creatures", "textures/entity/c5_bird_9.png");

	public C5Bird9Renderer(EntityRendererProvider.Context context) {
		super(context, new C5Bird9Model(context.bakeLayer(MyCreaturesModClient.C5_BIRD_9_LAYER)), 0.79F);
	}

	@Override
	public ResourceLocation getTextureLocation(C5Bird9Entity entity) {
		return TEXTURE;
	}
}
