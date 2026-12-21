package net.mycreatures.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.mycreatures.entity.MyCreatureEntity;

public class MyCreatureRenderer extends MobRenderer<MyCreatureEntity, MyCreatureModel> {
	private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("my_creatures", "textures/entity/my_creature.png");

	public MyCreatureRenderer(EntityRendererProvider.Context context) {
		super(context, new MyCreatureModel(context.bakeLayer(MyCreaturesModClient.MY_CREATURE_LAYER)), 2.25F);
	}

	@Override
	public ResourceLocation getTextureLocation(MyCreatureEntity entity) {
		return TEXTURE;
	}
}
