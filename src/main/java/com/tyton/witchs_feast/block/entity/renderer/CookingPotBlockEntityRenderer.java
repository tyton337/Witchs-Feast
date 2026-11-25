package com.tyton.witchs_feast.block.entity.renderer;

import com.tyton.witchs_feast.block.custom.CookingPotBlock;
import com.tyton.witchs_feast.block.entity.CookingPotBlockEntity;
import com.tyton.witchs_feast.item.ModItems;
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
  private static ItemStack spoon;   // created once, not every frame

  private final ItemRenderer itemRenderer;

  public CookingPotBlockEntityRenderer(BlockEntityRendererFactory.Context ctx) {
    this.itemRenderer = ctx.getItemRenderer();
  }

  @Override
  public void render(CookingPotBlockEntity entity, float tickDelta, MatrixStack matrices,
                     VertexConsumerProvider vertexConsumers, int light, int overlay) {
    World world = entity.getWorld();
    if (world == null) return;

    // Both flags are block state, so they are always in sync with the client
    BlockState state = entity.getCachedState();
    if (!state.get(CookingPotBlock.HAS_OUTPUT)) return;

    float angle = 0.0f;
    if (state.get(CookingPotBlock.IS_STIRRING)) {
      float time = world.getTime() + tickDelta;
      angle = (time % CookingPotBlockEntity.STIR_PERIOD) / CookingPotBlockEntity.STIR_PERIOD * (float) (Math.PI * 2.0);
    }
    float radius = 0.15f;

    matrices.push();
    matrices.translate(0.5 + Math.cos(angle) * radius, 0.38, 0.5 + Math.sin(angle) * radius);
    matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(25f));
    matrices.multiply(RotationAxis.POSITIVE_Y.rotation(-angle));

    if (spoon == null) spoon = new ItemStack(ModItems.COOKING_SPOON);
    itemRenderer.renderItem(spoon, ModelTransformationMode.FIXED, light, overlay,
        matrices, vertexConsumers, world, 0);
    matrices.pop();
  }
}