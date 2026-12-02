package com.catminer.fabric.client;

import com.catminer.fabric.CatMinerFabric;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import org.joml.Matrix4f;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;

@SuppressWarnings("null")
public final class CatSpriteRenderer {
	private static final int COLUMNS = 8;
	private static final int FRONT_FRAMES = 127;
	private static final int FRONT_ROWS = 16;
	private static final int BACK_FRAMES = 119;
	private static final int BACK_ROWS = 15;
	private static final long FRAME_MILLIS = 40L;
	private static final float SPRITE_WIDTH = 3.4F;
	private static final float SPRITE_HEIGHT = 2.4F;
	private static final Identifier FRONT_TEXTURE = CatMinerFabric.id("textures/entity/cat_front.png");
	private static final Identifier BACK_TEXTURE = CatMinerFabric.id("textures/entity/cat_back.png");

	private CatSpriteRenderer() {
	}

	public static void submit(AbstractClientPlayer player, LivingEntityRenderState state, PoseStack poseStack,
			SubmitNodeCollector collector, CameraRenderState cameraState) {
		Vec3 toCamera = cameraState.pos.subtract(player.position());
		boolean front = player.getLookAngle().dot(toCamera) > 0.0;
		int frames = front ? FRONT_FRAMES : BACK_FRAMES;
		int rows = front ? FRONT_ROWS : BACK_ROWS;
		int frame = (int) ((CatMinerFabricClient.miningElapsedMillis(player.getUUID()) / FRAME_MILLIS) % frames);
		int column = frame % COLUMNS;
		int row = frame / COLUMNS;
		float u0 = column / (float) COLUMNS;
		float u1 = (column + 1) / (float) COLUMNS;
		float v0 = row / (float) rows;
		float v1 = (row + 1) / (float) rows;
		Identifier texture = front ? FRONT_TEXTURE : BACK_TEXTURE;
		RenderType renderType = RenderTypes.entityTranslucent(texture);

		poseStack.pushPose();
		float billboardYaw = (float) Math.atan2(toCamera.x, toCamera.z);
		poseStack.mulPose(new Matrix4f().rotationY(billboardYaw));
		collector.submitCustomGeometry(poseStack, renderType, (pose, vertices) -> {
			addVertex(vertices, pose, -SPRITE_WIDTH / 2.0F, 0.0F, u0, v1, state.lightCoords);
			addVertex(vertices, pose, SPRITE_WIDTH / 2.0F, 0.0F, u1, v1, state.lightCoords);
			addVertex(vertices, pose, SPRITE_WIDTH / 2.0F, SPRITE_HEIGHT, u1, v0, state.lightCoords);
			addVertex(vertices, pose, -SPRITE_WIDTH / 2.0F, SPRITE_HEIGHT, u0, v0, state.lightCoords);
		});
		poseStack.popPose();
	}

	private static void addVertex(VertexConsumer vertices, PoseStack.Pose pose, float x, float y,
			float u, float v, int packedLight) {
		vertices.addVertex(pose, x, y, 0.0F)
				.setColor(255, 255, 255, 255)
				.setUv(u, v)
				.setOverlay(0)
				.setLight(packedLight)
				.setNormal(pose, 0.0F, 0.0F, 1.0F);
	}
}