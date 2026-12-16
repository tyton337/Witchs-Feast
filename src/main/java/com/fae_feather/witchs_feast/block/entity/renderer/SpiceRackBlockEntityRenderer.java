package com.fae_feather.witchs_feast.block.entity.renderer;

import com.fae_feather.witchs_feast.WitchsFeast;
import com.fae_feather.witchs_feast.block.custom.SpiceRackBlock;
import com.fae_feather.witchs_feast.block.entity.SpiceRackBlockEntity;
import com.fae_feather.witchs_feast.util.HerbUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

public class SpiceRackBlockEntityRenderer implements BlockEntityRenderer<SpiceRackBlockEntity> {
  private static final float[] JAR_MIN_X = {13.2f, 10.1f, 7.0f, 3.9f, 0.8f};
  private static final float[] JAR_MIN_Y = {9.2f, 4.2f};
  private static final float JAR_SIZE = 2f;
  private static final float JAR_MIN_Z = 12f;
  private static final float INSET = 0.02f;
  private static final int COLUMNS = JAR_MIN_X.length;

  public SpiceRackBlockEntityRenderer(BlockEntityRendererFactory.Context context) {
  }

  @Override
  public void render(SpiceRackBlockEntity entity, float tickDelta, MatrixStack matrices,
                     VertexConsumerProvider vertexConsumers, int light, int overlay) {
    Direction facing = entity.getCachedState().get(SpiceRackBlock.FACING);
    VertexConsumer buffer = vertexConsumers.getBuffer(
        RenderLayer.getEntityCutoutNoCull(PlayerScreenHandler.BLOCK_ATLAS_TEXTURE));

    matrices.push();
    matrices.translate(0.5f, 0f, 0.5f);
    matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-(facing.asRotation() + 180f)));
    matrices.translate(-0.5f, 0f, -0.5f);

    for (int jar = 0; jar < SpiceRackBlockEntity.JARS; jar++) {
      float fill = entity.getFill(jar);
      if (fill <= 0f) continue;
      Sprite sprite = jarSprite(entity.getStack(jar));
      if (sprite == null) continue;

      float x0 = JAR_MIN_X[jar % COLUMNS] + INSET;
      float y0 = JAR_MIN_Y[jar / COLUMNS] + INSET;
      float z0 = JAR_MIN_Z + INSET;
      float x1 = x0 + JAR_SIZE - 2 * INSET;
      float z1 = z0 + JAR_SIZE - 2 * INSET;
      float y1 = y0 + (JAR_SIZE - 2 * INSET) * fill;
      drawContents(matrices, buffer, sprite, fill, x0 / 16f, y0 / 16f, z0 / 16f, x1 / 16f, y1 / 16f, z1 / 16f, light);
    }
    matrices.pop();
  }

  private static Sprite jarSprite(ItemStack stack) {
    String herb = HerbUtil.groundHerbName(stack.getItem());
    if (herb == null) return null;
    Identifier id = new Identifier(WitchsFeast.MOD_ID, "block/" + HerbUtil.slug(herb) + "_jar");
    return MinecraftClient.getInstance().getSpriteAtlas(PlayerScreenHandler.BLOCK_ATLAS_TEXTURE).apply(id);
  }

  private static void drawContents(MatrixStack matrices, VertexConsumer buffer, Sprite sprite, float fill,
                                   float x0, float y0, float z0, float x1, float y1, float z1, int light) {
    Matrix4f pos = matrices.peek().getPositionMatrix();
    Matrix3f normal = matrices.peek().getNormalMatrix();
    float u0 = sprite.getMinU(), u1 = sprite.getMaxU();
    float vTop = sprite.getFrameV(16f * (1f - fill)), vBottom = sprite.getMaxV();

    // North
    quad(buffer, pos, normal, light, 0, 0, -1,
        x1, y0, z0, u0, vBottom, x0, y0, z0, u1, vBottom, x0, y1, z0, u1, vTop, x1, y1, z0, u0, vTop);
    // South
    quad(buffer, pos, normal, light, 0, 0, 1,
        x0, y0, z1, u0, vBottom, x1, y0, z1, u1, vBottom, x1, y1, z1, u1, vTop, x0, y1, z1, u0, vTop);
    // West
    quad(buffer, pos, normal, light, -1, 0, 0,
        x0, y0, z0, u0, vBottom, x0, y0, z1, u1, vBottom, x0, y1, z1, u1, vTop, x0, y1, z0, u0, vTop);
    // East
    quad(buffer, pos, normal, light, 1, 0, 0,
        x1, y0, z1, u0, vBottom, x1, y0, z0, u1, vBottom, x1, y1, z0, u1, vTop, x1, y1, z1, u0, vTop);
    // Top
    float v0 = sprite.getMinV();
    quad(buffer, pos, normal, light, 0, 1, 0,
        x0, y1, z1, u0, vBottom, x1, y1, z1, u1, vBottom, x1, y1, z0, u1, v0, x0, y1, z0, u0, v0);
  }

  private static void quad(VertexConsumer buffer, Matrix4f pos, Matrix3f normal, int light,
                           float nx, float ny, float nz,
                           float xa, float ya, float za, float ua, float va,
                           float xb, float yb, float zb, float ub, float vb,
                           float xc, float yc, float zc, float uc, float vc,
                           float xd, float yd, float zd, float ud, float vd) {
    vertex(buffer, pos, normal, light, nx, ny, nz, xa, ya, za, ua, va);
    vertex(buffer, pos, normal, light, nx, ny, nz, xb, yb, zb, ub, vb);
    vertex(buffer, pos, normal, light, nx, ny, nz, xc, yc, zc, uc, vc);
    vertex(buffer, pos, normal, light, nx, ny, nz, xd, yd, zd, ud, vd);
  }

  private static void vertex(VertexConsumer buffer, Matrix4f pos, Matrix3f normal, int light,
                             float nx, float ny, float nz, float x, float y, float z, float u, float v) {
    buffer.vertex(pos, x, y, z)
        .color(255, 255, 255, 255)
        .texture(u, v)
        .overlay(OverlayTexture.DEFAULT_UV)
        .light(light)
        .normal(normal, nx, ny, nz)
        .next();
  }
}
