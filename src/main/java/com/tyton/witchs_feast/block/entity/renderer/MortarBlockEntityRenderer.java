package com.tyton.witchs_feast.block.entity.renderer;

import com.tyton.witchs_feast.block.ModBlocks;
import com.tyton.witchs_feast.block.entity.MortarBlockEntity;
import com.tyton.witchs_feast.item.ModItems;
import net.minecraft.block.Block;
import net.minecraft.block.HorizontalFacingBlock;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.world.World;

import java.util.HashMap;
import java.util.Map;

public class MortarBlockEntityRenderer implements BlockEntityRenderer<MortarBlockEntity> {
  private static final float BOWL_HEIGHT = 0.3125f;
  private static final float PESTLE_PERIOD = 24f;   // ticks for one full turn

  private static final Map<Block, ItemStack> PESTLES = new HashMap<>();

  private final ItemRenderer itemRenderer;

  public MortarBlockEntityRenderer(BlockEntityRendererFactory.Context ctx) {
    this.itemRenderer = ctx.getItemRenderer();
  }

  @Override
  public void render(MortarBlockEntity entity, float tickDelta, MatrixStack matrices,
                     VertexConsumerProvider vertexConsumers, int light, int overlay) {
    World world = entity.getWorld();
    if (world == null) return;

    Direction facing = entity.getCachedState().get(HorizontalFacingBlock.FACING);

    renderIngredient(entity.getStack(0), 0.22f, matrices, vertexConsumers, world, entity, light, overlay);
    renderIngredient(entity.getStack(1), 0.12f, matrices, vertexConsumers, world, entity, light, overlay);
    renderPestle(entity, tickDelta, matrices, vertexConsumers, world, facing, light, overlay);
  }

  private void renderIngredient(ItemStack stack, float y, MatrixStack matrices,
                                VertexConsumerProvider consumers, World world,
                                MortarBlockEntity entity, int light, int overlay) {
    if (stack.isEmpty()) return;
    matrices.push();
    matrices.translate(0.5, y, 0.5);
    matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(90));
    matrices.scale(0.35f, 0.35f, 0.35f);
    itemRenderer.renderItem(stack, ModelTransformationMode.FIXED, light, overlay, matrices, consumers, world,
        (int) entity.getPos().asLong());
    matrices.pop();
  }

  private void renderPestle(MortarBlockEntity entity, float tickDelta, MatrixStack matrices,
                            VertexConsumerProvider vertexConsumers, World world,
                            Direction facing, int light, int overlay) {
    matrices.push();
    matrices.translate(0.5f, BOWL_HEIGHT, 0.5f);
    applyRotation(matrices, facing);

    if (entity.isWorking()) {
      // Driven by world time, not by the block entity's progress, which isn't sent every tick
      float time = world.getTime() + tickDelta;
      float angle = (time % PESTLE_PERIOD) / PESTLE_PERIOD * 360f;
      matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(angle));
    }

    matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(30f));
    matrices.translate(-0.1f, 0.5f, -0.1f);

    itemRenderer.renderItem(pestleFor(entity.getCachedState().getBlock()), ModelTransformationMode.FIXED,
        light, overlay, matrices, vertexConsumers, world, (int) entity.getPos().asLong());

    matrices.pop();
  }

  /**
   * One cached stack per mortar type, instead of a new ItemStack and a 13-step if chain every frame.
   */
  private static ItemStack pestleFor(Block block) {
    if (PESTLES.isEmpty()) {
      PESTLES.put(ModBlocks.ANDESITE_MORTAR, new ItemStack(ModItems.ANDESITE_PESTLE));
      PESTLES.put(ModBlocks.BASALT_MORTAR, new ItemStack(ModItems.BASALT_PESTLE));
      PESTLES.put(ModBlocks.BLACKSTONE_MORTAR, new ItemStack(ModItems.BLACKSTONE_PESTLE));
      PESTLES.put(ModBlocks.DARK_PRISMARINE_MORTAR, new ItemStack(ModItems.DARK_PRISMARINE_PESTLE));
      PESTLES.put(ModBlocks.DEEPSLATE_MORTAR, new ItemStack(ModItems.DEEPSLATE_PESTLE));
      PESTLES.put(ModBlocks.DIORITE_MORTAR, new ItemStack(ModItems.DIORITE_PESTLE));
      PESTLES.put(ModBlocks.ENDSTONE_MORTAR, new ItemStack(ModItems.ENDSTONE_PESTLE));
      PESTLES.put(ModBlocks.GRANITE_MORTAR, new ItemStack(ModItems.GRANITE_PESTLE));
      PESTLES.put(ModBlocks.OBSIDIAN_MORTAR, new ItemStack(ModItems.OBSIDIAN_PESTLE));
      PESTLES.put(ModBlocks.PRISMARINE_MORTAR, new ItemStack(ModItems.PRISMARINE_PESTLE));
      PESTLES.put(ModBlocks.QUARTZ_MORTAR, new ItemStack(ModItems.QUARTZ_PESTLE));
      PESTLES.put(ModBlocks.STONE_MORTAR, new ItemStack(ModItems.STONE_PESTLE));
      PESTLES.put(ModBlocks.TUFF_MORTAR, new ItemStack(ModItems.TUFF_PESTLE));
    }
    ItemStack stack = PESTLES.get(block);
    return stack != null ? stack : PESTLES.get(ModBlocks.STONE_MORTAR);
  }

  private void applyRotation(MatrixStack matrices, Direction facing) {
    switch (facing) {
      case SOUTH -> matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180));
      case WEST -> matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(90));
      case EAST -> matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(270));
      default -> {
      }
    }
  }
}