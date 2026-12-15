package com.fae_feather.witchs_feast.block.entity.renderer;

import com.fae_feather.witchs_feast.block.custom.CookingPotBlock;
import com.fae_feather.witchs_feast.block.entity.CookingPotBlockEntity;
import com.fae_feather.witchs_feast.item.ModItems;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.world.World;

public class CookingPotBlockEntityRenderer implements BlockEntityRenderer<CookingPotBlockEntity> {
  private static ItemStack spoon;
  private final ItemRenderer itemRenderer;

  public CookingPotBlockEntityRenderer(BlockEntityRendererFactory.Context ctx) {
    this.itemRenderer = ctx.getItemRenderer();
  }

  @Override
  public void render(CookingPotBlockEntity entity, float tickDelta, MatrixStack matrices,
                     VertexConsumerProvider vertexConsumers, int light, int overlay) {
    World world = entity.getWorld();
    if (world == null) return;

    BlockState state = entity.getCachedState();
    if (!state.get(CookingPotBlock.HAS_OUTPUT)) return;

    float angle = 0.0f;
    if (state.get(CookingPotBlock.IS_STIRRING)) {
      float time = world.getTime() + tickDelta;
      angle = (time % CookingPotBlockEntity.STIR_PERIOD) / CookingPotBlockEntity.STIR_PERIOD * (float) (Math.PI * 2.0);
    }
    float radius = 0.08f;
    float tiltDegrees = 20f;
    float floorY = 0.115f;

    matrices.push();
    matrices.translate(0.5 + Math.cos(angle) * radius, floorY, 0.5 + Math.sin(angle) * radius);
    matrices.multiply(RotationAxis.POSITIVE_Y.rotation(-angle));
    matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(-tiltDegrees));
    matrices.translate(0.0, 0.5, 0.0);

    if (spoon == null) spoon = new ItemStack(ModItems.COOKING_SPOON);
    itemRenderer.renderItem(spoon, ModelTransformationMode.FIXED, light, overlay,
        matrices, vertexConsumers, world, 0);
    matrices.pop();
  }
}
