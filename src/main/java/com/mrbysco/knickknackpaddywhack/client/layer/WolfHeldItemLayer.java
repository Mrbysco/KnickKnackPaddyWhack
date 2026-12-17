package com.mrbysco.knickknackpaddywhack.client.layer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.WolfModel;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class WolfHeldItemLayer extends RenderLayer<Wolf, WolfModel<Wolf>> {
	private final ItemInHandRenderer itemInHandRenderer;

	public WolfHeldItemLayer(RenderLayerParent<Wolf, WolfModel<Wolf>> renderer, ItemInHandRenderer itemInHandRenderer) {
		super(renderer);
		this.itemInHandRenderer = itemInHandRenderer;
	}

	public void render(
			PoseStack poseStack,
			MultiBufferSource buffer,
			int packedLight,
			Wolf livingEntity,
			float limbSwing,
			float limbSwingAmount,
			float partialTicks,
			float ageInTicks,
			float netHeadYaw,
			float headPitch
	) {
		if (livingEntity.isBaby()) {
			return;
		}
		boolean flag = livingEntity.isSleeping();
		poseStack.pushPose();

		poseStack.translate(this.getParentModel().head.x / 16.0F, this.getParentModel().head.y / 16.0F, this.getParentModel().head.z / 16.0F);
		poseStack.translate(0, -0.1F, 0);
		float f1 = livingEntity.getHeadRollAngle(partialTicks);
		poseStack.mulPose(Axis.ZP.rotation(f1));
		poseStack.mulPose(Axis.YP.rotationDegrees(netHeadYaw));
		poseStack.mulPose(Axis.XP.rotationDegrees(headPitch));
		if (flag) {
			poseStack.translate(0.46F, 0.26F, 0.22F);
		} else {
			poseStack.translate(0.06F, 0.27F, -0.5F);
		}

		poseStack.mulPose(Axis.XP.rotationDegrees(90.0F));
		if (flag) {
			poseStack.mulPose(Axis.ZP.rotationDegrees(90.0F));
		}

		ItemStack itemstack = livingEntity.getItemBySlot(EquipmentSlot.MAINHAND);
		this.itemInHandRenderer.renderItem(livingEntity, itemstack, ItemDisplayContext.GROUND, false, poseStack, buffer, packedLight);
		poseStack.popPose();
	}
}
