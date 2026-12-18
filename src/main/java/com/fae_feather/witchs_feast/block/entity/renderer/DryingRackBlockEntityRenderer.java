package com.fae_feather.witchs_feast.block.entity.renderer;

import com.fae_feather.witchs_feast.block.custom.DryingHerbsBlock;
import com.fae_feather.witchs_feast.block.entity.DryingRackBlockEntity;
import com.fae_feather.witchs_feast.util.HerbUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.texture.SpriteContents;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.world.World;

import java.util.HashMap;
import java.util.Map;

public class DryingRackBlockEntityRenderer implements BlockEntityRenderer<DryingRackBlockEntity> {
  private static final float HANG_Y = 6.2f / 16f;
  private static final float RADIUS = 7.7f / 16f;
  private static final float NON_HERB_SCALE = 0.5f;
  private static final float NON_HERB_DROP = 3f / 16f;

  private final ItemRenderer itemRenderer;
  private Map<Item, Identifier> dryingModels;

  public DryingRackBlockEntityRenderer(BlockEntityRendererFactory.Context context) {
    this.itemRenderer = context.getItemRenderer();
  }

  @Override
  public void render(DryingRackBlockEntity entity, float tickDelta, MatrixStack matrices,
                     VertexConsumerProvider vertexConsumers, int light, int overlay) {
    World world = entity.getWorld();
    if (world == null) return;

    Direction facing = entity.getCachedState().get(DryingHerbsBlock.FACING);
    BlockPos pos = entity.getPos();
    int seed = (int) pos.asLong();
    float step = 360f / DryingRackBlockEntity.LANES;

    for (int lane = 0; lane < DryingRackBlockEntity.LANES; lane++) {
      ItemStack stack = entity.getHangingStack(lane);
      if (stack.isEmpty()) continue;

      Identifier dryingModelId = dryingModels().get(stack.getItem());
      boolean prerotated = dryingModelId != null;
      BakedModel model = dryingModelId != null
          ? MinecraftClient.getInstance().getBakedModelManager().getModel(dryingModelId)
          : itemRenderer.getModel(stack, world, null, seed + lane);
      SpriteContents sprite = model.getParticleSprite().getContents();
      float aspect = (float) sprite.getHeight() / sprite.getWidth();
      boolean herb = prerotated || HerbUtil.DRIED_HERBS.containsValue(stack.getItem());
      float scale = herb ? 1f : NON_HERB_SCALE;
      float drop = herb ? 0f : NON_HERB_DROP;

      matrices.push();
      matrices.translate(0.5f, HANG_Y, 0.5f);
      matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-facing.asRotation()));
      matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees((lane - 1) * step));
      matrices.translate(0f, -scale * aspect / 2f - drop, RADIUS);
      if (!prerotated) matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(180));
      matrices.scale(scale, scale * aspect, scale);
      itemRenderer.renderItem(stack, ModelTransformationMode.FIXED, false, matrices, vertexConsumers,
          light, OverlayTexture.DEFAULT_UV, model);
      matrices.pop();
    }
  }

  private Map<Item, Identifier> dryingModels() {
    if (dryingModels == null) {
      dryingModels = new HashMap<>();
      for (String herb : HerbUtil.HERBS) {
        dryingModels.put(HerbUtil.getHerb(HerbUtil.slug(herb)), HerbUtil.dryingModelId(herb));
      }
    }
    return dryingModels;
  }

  @Override
  public boolean rendersOutsideBoundingBox(DryingRackBlockEntity entity) {
    return true;
  }
}
