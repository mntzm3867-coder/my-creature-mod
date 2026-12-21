package net.mycreatures.client;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.mycreatures.entity.MagmaHoundEntity;

/**
 * نموذج Java مولّد (نقاط ارتكاز ودوران لكل جزء، تحويل y-للأسفل حول 24).
 */
public class MagmaHoundModel extends HierarchicalModel<MagmaHoundEntity> {
	private final ModelPart root;

	private final ModelPart tail;
	private final ModelPart legFl;
	private final ModelPart legFr;
	private final ModelPart legBl;
	private final ModelPart legBr;


	public MagmaHoundModel(ModelPart root) {
		this.root = root;

		this.tail = root.getChild("tail");
		this.legFl = root.getChild("leg_fl");
		this.legFr = root.getChild("leg_fr");
		this.legBl = root.getChild("leg_bl");
		this.legBr = root.getChild("leg_br");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshDefinition = new MeshDefinition();
		PartDefinition root = meshDefinition.getRoot();
		root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0)
				.addBox(-4.9F, -5.15F, -6.3F, 9.8F, 8.4F, 12.6F, new CubeDeformation(0.0F)),
				PartPose.offset(0F, 16F, 0F));
		root.addOrReplaceChild("cracks", CubeListBuilder.create()
				.texOffs(0, 22)
				.addBox(-3.5F, -2.63F, -4.2F, 7F, 0.84F, 8.4F, new CubeDeformation(0.0F)),
				PartPose.offset(0F, 14F, 0F));
		root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(32, 22)
				.addBox(-3.5F, -5.15F, -4.2F, 7F, 7F, 6.3F, new CubeDeformation(0.0F)),
				PartPose.offset(0F, 13F, -5F));
		root.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(0, 36)
				.addBox(-2.1F, -2.77F, -2.8F, 4.2F, 2.52F, 2.8F, new CubeDeformation(0.0F)),
				PartPose.offset(0F, 14.5F, -8F));
		root.addOrReplaceChild("mouth", CubeListBuilder.create()
				.texOffs(15, 36)
				.addBox(-1.4F, -1.23F, -2.1F, 2.8F, 1.12F, 1.4F, new CubeDeformation(0.0F)),
				PartPose.offset(0F, 13F, -9F));
		root.addOrReplaceChild("ear_l", CubeListBuilder.create()
				.texOffs(24, 36)
				.addBox(-0.56F, -3.75F, -0.7F, 1.4F, 2.8F, 1.68F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(2F, 10.5F, -7F, 0F, 0F, -0.17F));
		root.addOrReplaceChild("ear_r", CubeListBuilder.create()
				.texOffs(32, 36)
				.addBox(-0.84F, -3.75F, -0.7F, 1.4F, 2.8F, 1.68F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-2F, 10.5F, -7F, 0F, 0F, 0.17F));
		root.addOrReplaceChild("eye_l", CubeListBuilder.create()
				.texOffs(39, 36)
				.addBox(1.54F, -2.91F, -11.9F, 1.26F, 1.4F, 0.7F, new CubeDeformation(0.0F)),
				PartPose.offset(0F, 13F, 0F));
		root.addOrReplaceChild("eye_r", CubeListBuilder.create()
				.texOffs(44, 36)
				.addBox(-2.8F, -2.91F, -11.9F, 1.26F, 1.4F, 0.7F, new CubeDeformation(0.0F)),
				PartPose.offset(0F, 13F, 0F));
		root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(0, 43)
				.addBox(-1.4F, -2.35F, 0.7F, 2.8F, 2.8F, 5.6F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0F, 17F, 4F, 0.45F, 0F, 0F));
		root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
				.texOffs(18, 43)
				.addBox(-1.19F, -0.95F, -3.57F, 2.14F, 5.95F, 2.14F, new CubeDeformation(0.0F)),
				PartPose.offset(2.2F, 19F, 0F));
		root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
				.texOffs(27, 43)
				.addBox(-0.95F, -0.95F, -3.57F, 2.14F, 5.95F, 2.14F, new CubeDeformation(0.0F)),
				PartPose.offset(-2.2F, 19F, 0F));
		root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
				.texOffs(37, 43)
				.addBox(-1.19F, -0.95F, 2.38F, 2.14F, 5.95F, 2.14F, new CubeDeformation(0.0F)),
				PartPose.offset(2.2F, 19F, 0F));
		root.addOrReplaceChild("leg_br", CubeListBuilder.create()
				.texOffs(47, 43)
				.addBox(-0.95F, -0.95F, 2.38F, 2.14F, 5.95F, 2.14F, new CubeDeformation(0.0F)),
				PartPose.offset(-2.2F, 19F, 0F));
		return LayerDefinition.create(meshDefinition, 64, 32);
	}

	@Override
	public ModelPart root() {
		return this.root;
	}

	@Override
	public void setupAnim(MagmaHoundEntity entity, float limbAngle, float limbDistance, float ageInTicks, float headYaw, float headPitch) {
		this.legFl.xRot = net.minecraft.util.Mth.cos(limbAngle * 0.6662F + 0.0F) * 1.4F * limbDistance;
		this.legFr.xRot = net.minecraft.util.Mth.cos(limbAngle * 0.6662F + 3.1416F) * 1.4F * limbDistance;
		this.legBl.xRot = net.minecraft.util.Mth.cos(limbAngle * 0.6662F + 0.0F) * 1.4F * limbDistance;
		this.legBr.xRot = net.minecraft.util.Mth.cos(limbAngle * 0.6662F + 3.1416F) * 1.4F * limbDistance;
		this.tail.yRot = net.minecraft.util.Mth.sin(ageInTicks * 0.35F) * 0.35F;
	}
}
