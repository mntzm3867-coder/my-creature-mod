package net.mycreatures.client;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.mycreatures.entity.MyCreatureEntity;

/**
 * نموذج Java مولّد (نقاط ارتكاز ودوران لكل جزء، تحويل y-للأسفل حول 24).
 */
public class MyCreatureModel extends HierarchicalModel<MyCreatureEntity> {
	private final ModelPart root;

	public MyCreatureModel(ModelPart root) {
		this.root = root;
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshDefinition = new MeshDefinition();
		PartDefinition root = meshDefinition.getRoot();
		root.addOrReplaceChild("torso", CubeListBuilder.create()
				.texOffs(0, 0)
				.addBox(-6F, -9F, -4F, 12F, 18F, 8F, new CubeDeformation(0.0F)),
				PartPose.offset(0F, 5F, 0F));
		root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(0, 0)
				.addBox(-4F, -8F, -4F, 8F, 8F, 8F, new CubeDeformation(0.0F)),
				PartPose.offset(0F, -4F, 0F));
		root.addOrReplaceChild("horns_l", CubeListBuilder.create()
				.texOffs(0, 0)
				.addBox(0F, -3F, -1F, 2F, 5F, 2F, new CubeDeformation(0.0F)),
				PartPose.offset(4F, -12F, 0F));
		root.addOrReplaceChild("horns_r", CubeListBuilder.create()
				.texOffs(0, 0)
				.addBox(-2F, -3F, -1F, 2F, 5F, 2F, new CubeDeformation(0.0F)),
				PartPose.offset(-4F, -12F, 0F));
		root.addOrReplaceChild("arm_l", CubeListBuilder.create()
				.texOffs(0, 0)
				.addBox(0F, 0F, -2F, 3F, 14F, 4F, new CubeDeformation(0.0F)),
				PartPose.offset(6F, 0F, 0F));
		root.addOrReplaceChild("arm_r", CubeListBuilder.create()
				.texOffs(0, 0)
				.addBox(-3F, 0F, -2F, 3F, 14F, 4F, new CubeDeformation(0.0F)),
				PartPose.offset(-6F, 0F, 0F));
		root.addOrReplaceChild("leg_l", CubeListBuilder.create()
				.texOffs(0, 0)
				.addBox(-2F, 0F, -2.5F, 4F, 10F, 5F, new CubeDeformation(0.0F)),
				PartPose.offset(3F, 14F, 0F));
		root.addOrReplaceChild("leg_r", CubeListBuilder.create()
				.texOffs(0, 0)
				.addBox(-2F, 0F, -2.5F, 4F, 10F, 5F, new CubeDeformation(0.0F)),
				PartPose.offset(-3F, 14F, 0F));
		root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 0)
				.addBox(-1F, -2F, 0F, 2F, 2F, 10F, new CubeDeformation(0.0F)),
				PartPose.offset(0F, 12F, 4F));
		return LayerDefinition.create(meshDefinition, 64, 32);
	}

	@Override
	public ModelPart root() {
		return this.root;
	}

	@Override
	public void setupAnim(MyCreatureEntity entity, float limbAngle, float limbDistance, float ageInTicks, float headYaw, float headPitch) {
	}
}
