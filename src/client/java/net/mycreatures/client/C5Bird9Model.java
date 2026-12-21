package net.mycreatures.client;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.mycreatures.entity.C5Bird9Entity;

/**
 * نموذج Java مولّد (نقاط ارتكاز ودوران لكل جزء، تحويل y-للأسفل حول 24).
 */
public class C5Bird9Model extends HierarchicalModel<C5Bird9Entity> {
	private final ModelPart root;

	private final ModelPart wingL;
	private final ModelPart wingL2;
	private final ModelPart tail;
	private final ModelPart tailFan;
	private final ModelPart leg0;
	private final ModelPart foot0;
	private final ModelPart leg1;
	private final ModelPart foot1;
	private final ModelPart wingR;


	public C5Bird9Model(ModelPart root) {
		this.root = root;

		this.wingL = root.getChild("wing_l");
		this.wingL2 = root.getChild("wing_l2");
		this.tail = root.getChild("tail");
		this.tailFan = root.getChild("tail_fan");
		this.leg0 = root.getChild("leg_0");
		this.foot0 = root.getChild("foot_0");
		this.leg1 = root.getChild("leg_1");
		this.foot1 = root.getChild("foot_1");
		this.wingR = root.getChild("wing_r");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshDefinition = new MeshDefinition();
		PartDefinition root = meshDefinition.getRoot();
		root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0)
				.addBox(-3.43F, 1.72F, -4.8F, 6.86F, 6.18F, 10.3F, new CubeDeformation(0.0F)),
				PartPose.offset(0F, 12F, 0F));
		root.addOrReplaceChild("belly", CubeListBuilder.create()
				.texOffs(35, 0)
				.addBox(-2.43F, 2.47F, -3.43F, 4.86F, 3.43F, 8.24F, new CubeDeformation(0.0F)),
				PartPose.offset(0F, 14F, 0F));
		root.addOrReplaceChild("neck", CubeListBuilder.create()
				.texOffs(0, 17)
				.addBox(-1.5F, -0.09F, -1.5F, 3F, 4.99F, 3F, new CubeDeformation(0.0F)),
				PartPose.offset(0F, 9.51F, 0F));
		root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(13, 17)
				.addBox(-2.2F, 0.5F, -2.2F, 4.4F, 4.4F, 4.4F, new CubeDeformation(0.0F)),
				PartPose.offset(0F, 4.52F, 0F));
		root.addOrReplaceChild("beak", CubeListBuilder.create()
				.texOffs(32, 17)
				.addBox(-0.9F, 2.1F, -2.6F, 1.8F, 1.6F, 2.6F, new CubeDeformation(0.0F)),
				PartPose.offset(0F, 4.52F, -3F));
		root.addOrReplaceChild("eye_l", CubeListBuilder.create()
				.texOffs(41, 17)
				.addBox(1.7F, 1.5F, -1.4F, 0.6F, 1.4F, 1.4F, new CubeDeformation(0.0F)),
				PartPose.offset(0F, 4.52F, -2F));
		root.addOrReplaceChild("eye_r", CubeListBuilder.create()
				.texOffs(46, 17)
				.addBox(-2.3F, 1.5F, -1.4F, 0.6F, 1.4F, 1.4F, new CubeDeformation(0.0F)),
				PartPose.offset(0F, 4.52F, -2F));
		root.addOrReplaceChild("wing_l", CubeListBuilder.create()
				.texOffs(0, 27)
				.addBox(0F, 4.38F, -2.45F, 4.09F, 0.91F, 5.35F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.43F, 13F, 0F, 0F, 0F, -0.24F));
		root.addOrReplaceChild("wing_l2", CubeListBuilder.create()
				.texOffs(20, 27)
				.addBox(-0.26F, 4.51F, -1.78F, 1.56F, 0.71F, 4.02F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(9.72F, 13.5F, 0F, 0F, 0F, -0.24F));
		root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(32, 27)
				.addBox(-1.6F, 4.3F, 0.34F, 3.2F, 1.2F, 3.4F, new CubeDeformation(0.0F)),
				PartPose.offset(0F, 14F, 4.81F));
		root.addOrReplaceChild("tail_fan", CubeListBuilder.create()
				.texOffs(46, 27)
				.addBox(-2.4F, 4.2F, 3.34F, 4.8F, 0.9F, 2F, new CubeDeformation(0.0F)),
				PartPose.offset(0F, 14F, 4.81F));
		root.addOrReplaceChild("leg_0", CubeListBuilder.create()
				.texOffs(0, 35)
				.addBox(-0.45F, 1.3F, -0.4F, 0.9F, 3.6F, 0.9F, new CubeDeformation(0.0F)),
				PartPose.offset(1.35F, 18.5F, 0.8F));
		root.addOrReplaceChild("foot_0", CubeListBuilder.create()
				.texOffs(5, 35)
				.addBox(-0.75F, 4.9F, -1.4F, 1.5F, 0.6F, 2.2F, new CubeDeformation(0.0F)),
				PartPose.offset(1.35F, 18.5F, 0.8F));
		root.addOrReplaceChild("leg_1", CubeListBuilder.create()
				.texOffs(13, 35)
				.addBox(-0.45F, 1.3F, -0.4F, 0.9F, 3.6F, 0.9F, new CubeDeformation(0.0F)),
				PartPose.offset(-1.35F, 18.5F, 0.8F));
		root.addOrReplaceChild("foot_1", CubeListBuilder.create()
				.texOffs(18, 35)
				.addBox(-0.75F, 4.9F, -1.4F, 1.5F, 0.6F, 2.2F, new CubeDeformation(0.0F)),
				PartPose.offset(-1.35F, 18.5F, 0.8F));
		root.addOrReplaceChild("eye_r_15", CubeListBuilder.create()
				.texOffs(26, 35)
				.addBox(-2.3F, 1.5F, -1.4F, 0.6F, 1.4F, 1.4F, new CubeDeformation(0.0F)),
				PartPose.offset(0F, 4.52F, -2F));
		root.addOrReplaceChild("wing_r", CubeListBuilder.create()
				.texOffs(31, 35)
				.addBox(-4.09F, 4.38F, -2.45F, 4.09F, 0.91F, 5.35F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.43F, 13F, 0F, 0F, 0F, -0.24F));
		return LayerDefinition.create(meshDefinition, 64, 32);
	}

	@Override
	public ModelPart root() {
		return this.root;
	}

	@Override
	public void setupAnim(C5Bird9Entity entity, float limbAngle, float limbDistance, float ageInTicks, float headYaw, float headPitch) {
		this.leg0.xRot = net.minecraft.util.Mth.cos(limbAngle * 0.6662F + 0.0F) * 1.4F * limbDistance;
		this.foot0.xRot = net.minecraft.util.Mth.cos(limbAngle * 0.6662F + 3.1416F) * 1.4F * limbDistance;
		this.leg1.xRot = net.minecraft.util.Mth.cos(limbAngle * 0.6662F + 0.0F) * 1.4F * limbDistance;
		this.foot1.xRot = net.minecraft.util.Mth.cos(limbAngle * 0.6662F + 3.1416F) * 1.4F * limbDistance;
		this.wingL.zRot = -0.2F - net.minecraft.util.Mth.cos(ageInTicks * 0.6F) * 0.65F;
		this.wingL2.zRot = -0.2F - net.minecraft.util.Mth.cos(ageInTicks * 0.6F) * 0.65F;
		this.wingR.zRot = -0.2F - net.minecraft.util.Mth.cos(ageInTicks * 0.6F) * 0.65F;
		this.tail.yRot = net.minecraft.util.Mth.sin(ageInTicks * 0.35F) * 0.35F;
		this.tailFan.yRot = net.minecraft.util.Mth.sin(ageInTicks * 0.35F) * 0.35F;
	}
}
