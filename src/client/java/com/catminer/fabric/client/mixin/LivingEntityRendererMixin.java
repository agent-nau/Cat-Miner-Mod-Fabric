package com.catminer.fabric.client.mixin;

import com.catminer.fabric.client.CatMinerFabricClient;
import com.catminer.fabric.client.CatSpriteRenderer;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
@SuppressWarnings("null")
public class LivingEntityRendererMixin {
	@Inject(method = "submit", at = @At("HEAD"), cancellable = true)
	private void catminer$submit(LivingEntityRenderState state, PoseStack poseStack,
			SubmitNodeCollector collector, CameraRenderState cameraState, CallbackInfo callback) {
		if (!(state instanceof AvatarRenderState avatarState) || Minecraft.getInstance().level == null) {
			return;
		}

		if (Minecraft.getInstance().level.getEntity(avatarState.id) instanceof AbstractClientPlayer player
				&& CatMinerFabricClient.isMining(player.getUUID())) {
			CatSpriteRenderer.submit(player, state, poseStack, collector, cameraState);
			callback.cancel();
		}
	}
}