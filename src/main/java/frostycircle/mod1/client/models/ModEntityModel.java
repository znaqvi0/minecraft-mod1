package frostycircle.mod1.client.models;// Made with Blockbench 4.6.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import frostycircle.mod1.Mod1;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class ModEntityModel<T extends Entity> extends EntityModel<T>
{
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION =  new ModelLayerLocation(new ResourceLocation(Mod1.MOD_ID, "mod_entity"), "main");
	private final ModelPart FRLeg;
	private final ModelPart FLLeg;
	private final ModelPart helmet;
	private final ModelPart backpack;
	private final ModelPart bb_main;

	public ModEntityModel(ModelPart root) {
		this.FRLeg = root.getChild("FRLeg");
		this.FLLeg = root.getChild("FLLeg");
		this.helmet = root.getChild("helmet");
		this.backpack = root.getChild("backpack");
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition FRLeg = partdefinition.addOrReplaceChild("FRLeg", CubeListBuilder.create().texOffs(19, 0).addBox(-3.0F, -2.0F, -2.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition FLLeg = partdefinition.addOrReplaceChild("FLLeg", CubeListBuilder.create().texOffs(11, 20).addBox(1.0F, -2.0F, -2.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition helmet = partdefinition.addOrReplaceChild("helmet", CubeListBuilder.create().texOffs(14, 15).addBox(-2.0F, -11.0F, -4.0F, 5.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition backpack = partdefinition.addOrReplaceChild("backpack", CubeListBuilder.create().texOffs(0, 15).addBox(-2.0F, -10.0F, 2.0F, 5.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -12.0F, -3.0F, 7.0F, 10.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.bb_main.xRot = headPitch * (float) Math.PI/180F;
		this.bb_main.yRot = netHeadYaw * (float) Math.PI/180F;

		this.helmet.xRot = headPitch * (float) Math.PI/180F;
		this.helmet.yRot = netHeadYaw * (float) Math.PI/180F;

		this.backpack.xRot = headPitch * (float) Math.PI/180F;
		this.backpack.yRot = netHeadYaw * (float) Math.PI/180F;

		this.FRLeg.xRot = Mth.cos(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount;
		this.FLLeg.xRot = Mth.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
		//video 5 20:00
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		FRLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		FLLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		helmet.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		backpack.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		bb_main.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}