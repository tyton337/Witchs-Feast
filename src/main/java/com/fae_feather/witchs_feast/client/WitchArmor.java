package com.fae_feather.witchs_feast.client;

import com.fae_feather.witchs_feast.WitchsFeast;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.EntityModelPartNames;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;

public class WitchArmor extends BipedEntityModel<LivingEntity> {
	public static final EntityModelLayer LAYER_LOCATION =
			new EntityModelLayer(new Identifier(WitchsFeast.MOD_ID, "witch_armor"), "main");
		public static Identifier texture(DyeColor color) {
		return new Identifier(WitchsFeast.MOD_ID, "textures/models/armor/witch_armor_" + color.getName() + ".png");
	}

	private final ModelPart armorHead;
	private final ModelPart armorBody;
	private final ModelPart pelvis;
	private final ModelPart armorRightArm;
	private final ModelPart armorLeftArm;
	private final ModelPart armorLeftLeg;
	private final ModelPart armorLeftBoot;
	private final ModelPart armorRightLeg;
	private final ModelPart armorRightBoot;

	public WitchArmor(ModelPart root) {
		super(root);
		this.armorHead = this.head.getChild("armorHead");
		this.armorBody = this.body.getChild("armorBody");
		this.pelvis = this.body.getChild("pelvis");
		this.armorRightArm = this.rightArm.getChild("armorRightArm");
		this.armorLeftArm = this.leftArm.getChild("armorLeftArm");
		this.armorLeftLeg = this.leftLeg.getChild("armorLeftLeg");
		this.armorLeftBoot = this.leftLeg.getChild("armorLeftBoot");
		this.armorRightLeg = this.rightLeg.getChild("armorRightLeg");
		this.armorRightBoot = this.rightLeg.getChild("armorRightBoot");
	}

	public void setVisibleFor(EquipmentSlot slot) {
		boolean chest = slot == EquipmentSlot.CHEST;
		boolean legs = slot == EquipmentSlot.LEGS;
		boolean feet = slot == EquipmentSlot.FEET;

		this.setVisible(false);
		this.head.visible = slot == EquipmentSlot.HEAD;
		this.rightArm.visible = chest;
		this.leftArm.visible = chest;
		this.body.visible = chest || legs;
		this.armorBody.visible = chest;
		this.pelvis.visible = legs;
		this.rightLeg.visible = legs || feet;
		this.leftLeg.visible = legs || feet;
		this.armorRightLeg.visible = legs;
		this.armorLeftLeg.visible = legs;
		this.armorRightBoot.visible = feet;
		this.armorLeftBoot.visible = feet;
	}

	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		modelPartData.addChild(EntityModelPartNames.HAT, ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 0.0F, 0.0F));
		ModelPartData bipedHead = modelPartData.addChild(EntityModelPartNames.HEAD, ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData armorHead = bipedHead.addChild("armorHead", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData cube_r1 = armorHead.addChild("cube_r1", ModelPartBuilder.create().uv(95, 0).cuboid(-0.1F, -3.3F, 2.5F, 2.0F, 4.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(-0.7817F, -10.4461F, 13.7045F, -3.0026F, -0.1059F, 0.6471F));

		ModelPartData cube_r2 = armorHead.addChild("cube_r2", ModelPartBuilder.create().uv(110, 4).cuboid(-0.3F, -4.3F, 1.4F, 2.5F, 4.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(-0.95F, -14.3917F, 10.8482F, -2.4871F, 0.0F, 0.0F));

		ModelPartData cube_r3 = armorHead.addChild("cube_r3", ModelPartBuilder.create().uv(77, 1).cuboid(-1.3F, -4.5F, 0.4F, 4.5F, 5.5F, 5.5F, new Dilation(0.0F)), ModelTransform.of(-0.95F, -15.7452F, 7.4566F, -2.1118F, 0.0F, 0.0F));

		ModelPartData cube_r4 = armorHead.addChild("cube_r4", ModelPartBuilder.create().uv(0, 31).cuboid(-3.6F, -4.5F, -1.0F, 6.5F, 5.5F, 6.5F, new Dilation(0.0F)), ModelTransform.of(0.35F, -14.8057F, 2.2618F, -1.5097F, 0.0F, 0.0F));

		ModelPartData cube_r5 = armorHead.addChild("cube_r5", ModelPartBuilder.create().uv(79, 14).cuboid(-3.1F, -4.5F, -1.6F, 8.5F, 5.5F, 8.5F, new Dilation(0.0F)), ModelTransform.of(-1.15F, -11.7949F, -1.3141F, -0.9163F, 0.0F, 0.0F));

		ModelPartData cube_r6 = armorHead.addChild("cube_r6", ModelPartBuilder.create().uv(39, 15).cuboid(-4.1F, -3.0F, -2.8F, 10.0F, 4.0F, 10.5F, new Dilation(0.0F))
		.uv(-1, 14).cuboid(-3.85F, -4.5F, -2.4F, 9.5F, 5.5F, 10.0F, new Dilation(0.0F)), ModelTransform.of(-0.9F, -7.5F, -2.3311F, -0.3491F, 0.0F, 0.0F));

		ModelPartData cube_r7 = armorHead.addChild("cube_r7", ModelPartBuilder.create().uv(91, 0).cuboid(3.0F, -1.0F, -5.1F, 3.0F, 1.0F, 13.5F, new Dilation(0.0F)), ModelTransform.of(-12.25F, -5.8976F, -2.2876F, -0.3316F, 0.0F, 0.0F));

		ModelPartData cube_r8 = armorHead.addChild("cube_r8", ModelPartBuilder.create().uv(0, 4).cuboid(3.0F, -1.0F, -7.7F, 2.0F, 1.0F, 2.5F, new Dilation(0.0F)), ModelTransform.of(3.15F, -2.0912F, 13.2799F, -0.1396F, 0.0F, 0.0F));

		ModelPartData cube_r9 = armorHead.addChild("cube_r9", ModelPartBuilder.create().uv(0, 0).cuboid(-5.0F, -1.0F, -7.7F, 2.0F, 1.0F, 2.5F, new Dilation(0.0F)), ModelTransform.of(-3.35F, -2.0912F, 13.2799F, -0.1396F, 0.0F, 0.0F));

		ModelPartData cube_r10 = armorHead.addChild("cube_r10", ModelPartBuilder.create().uv(47, 10).cuboid(-5.0F, -1.0F, -7.1F, 2.0F, 1.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(-3.35F, -4.1454F, -3.3197F, -0.733F, 0.0F, 0.0F));

		ModelPartData cube_r11 = armorHead.addChild("cube_r11", ModelPartBuilder.create().uv(39, 10).cuboid(3.0F, -1.0F, -7.1F, 2.0F, 1.0F, 2.0F, new Dilation(0.0F)), ModelTransform.of(3.15F, -4.1454F, -3.3197F, -0.733F, 0.0F, 0.0F));

		ModelPartData cube_r12 = armorHead.addChild("cube_r12", ModelPartBuilder.create().uv(58, 0).cuboid(3.0F, -1.0F, -5.1F, 3.0F, 1.0F, 13.5F, new Dilation(0.0F)), ModelTransform.of(3.15F, -5.8976F, -2.2876F, -0.3316F, 0.0F, 0.0F));

		ModelPartData cube_r13 = armorHead.addChild("cube_r13", ModelPartBuilder.create().uv(39, 5).cuboid(-6.5F, -1.0F, -8.1F, 12.5F, 1.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(0.15F, -4.1454F, -3.3197F, -0.733F, 0.0F, 0.0F));

		ModelPartData cube_r14 = armorHead.addChild("cube_r14", ModelPartBuilder.create().uv(39, 0).cuboid(-6.5F, -1.0F, 7.8F, 12.5F, 1.0F, 3.5F, new Dilation(0.0F)), ModelTransform.of(0.15F, -4.2484F, -2.0693F, -0.1396F, 0.0F, 0.0F));

		ModelPartData cube_r15 = armorHead.addChild("cube_r15", ModelPartBuilder.create().uv(0, 0).cuboid(-0.2F, -0.0795F, -0.3907F, 12.5F, 1.0F, 13.5F, new Dilation(0.0F)), ModelTransform.of(-6.15F, -8.3011F, -6.4406F, -0.3316F, 0.0F, 0.0F));

		ModelPartData bipedBody = modelPartData.addChild(EntityModelPartNames.BODY, ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData armorBody = bipedBody.addChild("armorBody", ModelPartBuilder.create().uv(104, 20).mirrored().cuboid(-4.751F, -1.1F, -4.2175F, 1.5F, 2.0F, 10.0F, new Dilation(0.0F)).mirrored(false)
		.uv(27, 31).cuboid(3.249F, -1.1F, -4.2175F, 1.5F, 2.0F, 10.0F, new Dilation(0.0F))
		.uv(70, 17).cuboid(-3.251F, -1.1F, 4.2825F, 6.5F, 2.0F, 1.5F, new Dilation(0.0F))
		.uv(111, 0).cuboid(-3.251F, -1.1F, -4.2175F, 2.0F, 2.0F, 1.0F, new Dilation(0.0F))
		.uv(0, 31).cuboid(1.249F, -1.1F, -4.2175F, 2.0F, 2.0F, 1.0F, new Dilation(0.0F))
		.uv(41, 31).cuboid(-4.001F, 0.7985F, 4.6575F, 8.0F, 9.0F, 0.5F, new Dilation(0.0F))
		.uv(59, 42).cuboid(3.999F, 0.7985F, -3.8425F, 0.5F, 9.0F, 9.0F, new Dilation(0.0F))
		.uv(110, 35).cuboid(1.999F, 0.7985F, -3.8425F, 2.0F, 9.0F, 1.0F, new Dilation(0.0F))
		.uv(117, 35).cuboid(-4.001F, 0.7985F, -3.8425F, 2.0F, 9.0F, 1.0F, new Dilation(0.0F))
		.uv(16, 43).cuboid(-4.501F, 0.7985F, -3.8425F, 0.5F, 9.0F, 9.0F, new Dilation(0.0F))
		.uv(79, 51).cuboid(-4.251F, -0.3015F, -2.3425F, 8.5F, 13.0F, 6.0F, new Dilation(0.0F))
		.uv(32, 55).cuboid(-4.251F, 6.9203F, -2.8425F, 8.5F, 3.0F, 6.5F, new Dilation(0.0F))
		.uv(10, 0).cuboid(-1.1825F, 6.6829F, -3.1595F, 0.5F, 3.5F, 0.5F, new Dilation(0.0F))
		.uv(117, 0).cuboid(0.8174F, 6.696F, -3.1595F, 0.5F, 3.5F, 0.5F, new Dilation(0.0F)), ModelTransform.pivot(0.001F, 0.0F, -0.6575F));

		ModelPartData cube_r16 = armorBody.addChild("cube_r16", ModelPartBuilder.create().uv(50, 6).cuboid(-0.8526F, -11.4275F, -2.3F, 0.5F, 11.0F, 9.0F, new Dilation(0.0F)), ModelTransform.of(-6.618F, 20.9279F, -1.5425F, 0.0F, 0.0F, 0.2618F));

		ModelPartData cube_r17 = armorBody.addChild("cube_r17", ModelPartBuilder.create().uv(50, 6).cuboid(-0.8526F, 0.4275F, -2.3F, 0.5F, 11.0F, 9.0F, new Dilation(0.0F)), ModelTransform.of(4.7119F, 9.1649F, -1.5425F, 0.0F, 0.0F, -0.2618F));

		ModelPartData cube_r18 = armorBody.addChild("cube_r18", ModelPartBuilder.create().uv(56, 12).cuboid(-0.2F, -11.4275F, -0.8526F, 2.5F, 11.0F, 0.5F, new Dilation(0.0F))
		.uv(50, 12).cuboid(-6.7F, -11.4275F, -0.8526F, 2.5F, 11.0F, 0.5F, new Dilation(0.0F)), ModelTransform.of(2.199F, 20.9279F, -5.9595F, -0.2618F, 0.0F, 0.0F));

		ModelPartData cube_r19 = armorBody.addChild("cube_r19", ModelPartBuilder.create().uv(50, 12).cuboid(-6.7F, 0.4275F, -0.8526F, 9.0F, 11.0F, 0.5F, new Dilation(0.0F)), ModelTransform.of(2.199F, 9.1649F, 5.3704F, 0.2618F, 0.0F, 0.0F));

		ModelPartData cube_r20 = armorBody.addChild("cube_r20", ModelPartBuilder.create().uv(68, 1).cuboid(-1.292F, 6.5174F, -1.1936F, 0.5F, 1.5F, 0.5F, new Dilation(0.0F)), ModelTransform.of(7.3277F, 11.0449F, -1.9659F, 0.0F, 0.0F, 1.5795F));

		ModelPartData cube_r21 = armorBody.addChild("cube_r21", ModelPartBuilder.create().uv(111, 6).cuboid(-1.292F, 6.5174F, -1.1936F, 0.5F, 1.5F, 0.5F, new Dilation(0.0F)), ModelTransform.of(7.3233F, 8.0449F, -1.9659F, 0.0F, 0.0F, 1.5795F));

		ModelPartData pelvis = bipedBody.addChild("pelvis", ModelPartBuilder.create().uv(35, 74).cuboid(-4.001F, 8.697F, -1.5925F, 8.0F, 3.0F, 4.5F, new Dilation(0.0F)), ModelTransform.pivot(0.001F, 0.0F, -0.6575F));

		ModelPartData bipedRightArm = modelPartData.addChild(EntityModelPartNames.RIGHT_ARM, ModelPartBuilder.create(), ModelTransform.pivot(-5.0F, 2.0F, 0.0F));

		ModelPartData armorRightArm = bipedRightArm.addChild("armorRightArm", ModelPartBuilder.create().uv(0, 43).mirrored().cuboid(-13.918F, 6.092F, -2.7685F, 5.5F, 3.0F, 5.5F, new Dilation(0.0F)).mirrored(false)
		.uv(4, 90).mirrored().cuboid(-13.658F, -2.103F, -2.5085F, 5.0F, 11.0F, 5.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.pivot(10.0F, 0.0F, 0.0F));

		ModelPartData cube_r22 = armorRightArm.addChild("cube_r22", ModelPartBuilder.create().uv(82, 29).mirrored().cuboid(0.3906F, -3.0462F, -5.6975F, 2.0F, 6.0F, 6.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(-12.2057F, -3.0877F, 2.716F, 0.0F, 0.0F, 1.2043F));

		ModelPartData bipedLeftArm = modelPartData.addChild(EntityModelPartNames.LEFT_ARM, ModelPartBuilder.create(), ModelTransform.pivot(5.0F, 2.0F, 0.0F));

		ModelPartData armorLeftArm = bipedLeftArm.addChild("armorLeftArm", ModelPartBuilder.create().uv(4, 90).cuboid(-1.342F, -2.103F, -2.5085F, 5.0F, 11.0F, 5.0F, new Dilation(0.0F))
		.uv(0, 43).cuboid(-1.582F, 6.092F, -2.7685F, 5.5F, 3.0F, 5.5F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData cube_r23 = armorLeftArm.addChild("cube_r23", ModelPartBuilder.create().uv(82, 29).cuboid(-2.3906F, -3.0462F, -5.6975F, 2.0F, 6.0F, 6.0F, new Dilation(0.0F)), ModelTransform.of(2.2057F, -3.0877F, 2.716F, 0.0F, 0.0F, -1.2043F));

		ModelPartData bipedLeftLeg = modelPartData.addChild(EntityModelPartNames.LEFT_LEG, ModelPartBuilder.create(), ModelTransform.pivot(2.0F, 12.0F, 0.0F));

		ModelPartData armorLeftLeg = bipedLeftLeg.addChild("armorLeftLeg", ModelPartBuilder.create().uv(38, 65).cuboid(2.0F, -14.003F, -2.25F, 4.0F, 11.5F, 4.5F, new Dilation(0.0F)), ModelTransform.pivot(-4.0F, 13.0F, 0.0F));

		ModelPartData armorLeftBoot = bipedLeftLeg.addChild("armorLeftBoot", ModelPartBuilder.create().uv(78, 70).cuboid(-2.2666F, 10.2F, -3.0F, 4.5F, 2.0F, 5.5F, new Dilation(0.0F))
		.uv(47, 41).cuboid(-2.2666F, 9.2F, -2.5F, 4.5F, 1.0F, 5.0F, new Dilation(0.0F))
		.uv(48, 41).cuboid(-2.2641F, 7.59F, -2.725F, 4.5F, 2.0F, 5.5F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData bipedRightLeg = modelPartData.addChild(EntityModelPartNames.RIGHT_LEG, ModelPartBuilder.create(), ModelTransform.pivot(-2.0F, 12.0F, 0.0F));

		ModelPartData armorRightLeg = bipedRightLeg.addChild("armorRightLeg", ModelPartBuilder.create().uv(109, 48).cuboid(-2.0F, -1.003F, -2.25F, 4.0F, 11.5F, 4.5F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData armorRightBoot = bipedRightLeg.addChild("armorRightBoot", ModelPartBuilder.create().uv(78, 70).mirrored().cuboid(-6.2334F, 10.2F, -3.0F, 4.5F, 2.0F, 5.5F, new Dilation(0.0F)).mirrored(false)
		.uv(47, 41).mirrored().cuboid(-6.2334F, 9.2F, -2.5F, 4.5F, 1.0F, 5.0F, new Dilation(0.0F)).mirrored(false)
		.uv(48, 41).mirrored().cuboid(-6.2359F, 7.59F, -2.725F, 4.5F, 2.0F, 5.5F, new Dilation(0.0F)).mirrored(false), ModelTransform.pivot(4.0F, 0.0F, 0.0F));
		return TexturedModelData.of(modelData, 128, 128);
	}
}
