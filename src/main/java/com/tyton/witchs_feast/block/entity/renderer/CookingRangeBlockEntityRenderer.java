package com.tyton.witchs_feast.block.entity.renderer;

import com.tyton.witchs_feast.block.custom.CookingRangeBlock;
import com.tyton.witchs_feast.block.entity.CookingRangeBlockEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;

public class CookingRangeBlockEntityRenderer implements BlockEntityRenderer<CookingRangeBlockEntity> {
  private static final Identifier FIRE_TEXTURE = new Identifier("witchs_feast", "textures/block/fire_static.png");

  public CookingRangeBlockEntityRenderer(BlockEntityRendererFactory.Context ctx) {
  }

  @Override
  public void render(CookingRangeBlockEntity entity, float tickDelta, MatrixStack matrices,
                     VertexConsumerProvider vertexConsumers, int light, int overlay) {

    // LIT is always in sync with the client; the block entity's own burn timer is not
    if (entity.getWorld() != null && entity.getCachedState().get(CookingRangeBlock.LIT)) {
      VertexConsumer buffer = vertexConsumers.getBuffer(RenderLayer.getEntityCutout(FIRE_TEXTURE));
      int glowLight = 15728880;
      int totalFrames = 32;
      long time = entity.getWorld().getTime();
      int frame = (int) ((time / 2) % totalFrames);
      float frameHeight = 1.0f / totalFrames;
      float vMin = frame * frameHeight;
      float vMax = (frame + 1) * frameHeight;

      matrices.push();

      matrices.translate(0.5, 0.2, 0.5);
      matrices.scale(0.6f, 0.6f, 0.6f);

      MatrixStack.Entry entry = matrices.peek();
      Matrix4f pos = entry.getPositionMatrix();
      drawFireQuad(pos, entry, buffer, -0.5f, 0.5f, vMin, vMax, glowLight);
      drawFireQuad(pos, entry, buffer, 0.5f, -0.5f, vMin, vMax, glowLight);
      matrices.pop();
    }
  }

  private void drawFireQuad(Matrix4f pos, MatrixStack.Entry entry, VertexConsumer buffer,
                            float z1, float z2, float vMin, float vMax, int light) {
    float x1 = -0.5f;
    float x2 = 0.5f;
    renderVertex(pos, entry, buffer, x1, 0, z1, 0, vMax, light);
    renderVertex(pos, entry, buffer, x2, 0, z2, 1, vMax, light);
    renderVertex(pos, entry, buffer, x2, 1, z2, 1, vMin, light);
    renderVertex(pos, entry, buffer, x1, 1, z1, 0, vMin, light);

    renderVertex(pos, entry, buffer, x2, 0, z2, 0, vMax, light);
    renderVertex(pos, entry, buffer, x1, 0, z1, 1, vMax, light);
    renderVertex(pos, entry, buffer, x1, 1, z1, 1, vMin, light);
    renderVertex(pos, entry, buffer, x2, 1, z2, 0, vMin, light);
  }

  private void renderVertex(Matrix4f positionMatrix, MatrixStack.Entry entry, VertexConsumer buffer,
                            float x, float y, float z, float u, float v, int light) {
    buffer.vertex(positionMatrix, x, y, z)
        .color(255, 255, 255, 255)
        .texture(u, v)
        .overlay(OverlayTexture.DEFAULT_UV)
        .light(light)
        .normal(entry.getNormalMatrix(), 0, 1, 0)
        .next();
  }
}