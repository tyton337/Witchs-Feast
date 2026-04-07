package com.tyton.witchs_feast.block.entity.renderer;

import com.tyton.witchs_feast.block.ModBlocks;
import com.tyton.witchs_feast.block.entity.MortarBlockEntity;
import com.tyton.witchs_feast.item.ModItems;
import net.minecraft.block.Block;
import net.minecraft.block.HorizontalFacingBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.world.World;

public class MortarBlockEntityRenderer implements BlockEntityRenderer<MortarBlockEntity> {

  private static final float BOWL_HEIGHT     = 0.3125f;
  private static final float PARTICLE_CHANCE = 0.05f;

  public MortarBlockEntityRenderer(BlockEntityRendererFactory.Context ctx) {}

  @Override
  public void render(MortarBlockEntity entity, float tickDelta, MatrixStack matrices,
                     VertexConsumerProvider vertexConsumers, int light, int overlay) {

    World world = entity.getWorld();
    if (world == null || !world.isClient()) return;

    Direction facing = entity.getCachedState().get(HorizontalFacingBlock.FACING);
    ItemStack inputStack  = entity.getStack(0);
    ItemStack outputStack = entity.getStack(1);
    int progress = entity.getPropertyDelegate().get(0);

    renderIngredient(inputStack,  0.22f, matrices, vertexConsumers, world, entity, light, overlay);
    renderIngredient(outputStack, 0.12f, matrices, vertexConsumers, world, entity, light, overlay);
    renderPestle(entity, tickDelta, matrices, vertexConsumers, world, facing, progress, light, overlay);
  }

  private void renderIngredient(ItemStack stack, float y, MatrixStack matrices,
                                VertexConsumerProvider consumers, World world,
                                MortarBlockEntity entity, int light, int overlay) {
    if (stack.isEmpty()) return;
    matrices.push();
    matrices.translate(0.5, y, 0.5);
    matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(90));
    matrices.scale(0.35f, 0.35f, 0.35f);
    MinecraftClient.getInstance().getItemRenderer().renderItem(stack,
        ModelTransformationMode.FIXED, light, overlay, matrices, consumers, world,
        (int) entity.getPos().asLong());
    matrices.pop();
  }

  private void renderPestle(MortarBlockEntity entity, float tickDelta, MatrixStack matrices,
                            VertexConsumerProvider vertexConsumers, World world,
                            Direction facing, int progress, int light, int overlay) {
    matrices.push();
    matrices.translate(0.5f, BOWL_HEIGHT, 0.5f);
    applyRotation(matrices, facing);

    if (progress > 0) {
      float smoothProgress = progress + tickDelta;
      float angle = (smoothProgress % 24f) / 24f * 360f;
      matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(angle));

      if (world.random.nextFloat() < PARTICLE_CHANCE) {
        world.addParticle(ParticleTypes.WITCH,
            entity.getPos().getX() + 0.5,
            entity.getPos().getY() + 0.4,
            entity.getPos().getZ() + 0.5,
            0, 0.02, 0);
      }
    }

    matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(30f));
    matrices.translate(-0.1f, 0.5f, -0.1f);

    ItemStack pestleStack = getPestleStack(entity);
    MinecraftClient.getInstance().getItemRenderer().renderItem(pestleStack,
        ModelTransformationMode.FIXED, light, overlay, matrices, vertexConsumers, world,
        (int) entity.getPos().asLong());

    matrices.pop();
  }

  private static ItemStack getPestleStack(MortarBlockEntity entity) {
    Block block = entity.getCachedState().getBlock();
    if (block == ModBlocks.ANDESITE_MORTAR)       return new ItemStack(ModItems.ANDESITE_PESTLE);
    if (block == ModBlocks.BASALT_MORTAR)         return new ItemStack(ModItems.BASALT_PESTLE);
    if (block == ModBlocks.BLACKSTONE_MORTAR)     return new ItemStack(ModItems.BLACKSTONE_PESTLE);
    if (block == ModBlocks.DARK_PRISMARINE_MORTAR)return new ItemStack(ModItems.DARK_PRISMARINE_PESTLE);
    if (block == ModBlocks.DEEPSLATE_MORTAR)      return new ItemStack(ModItems.DEEPSLATE_PESTLE);
    if (block == ModBlocks.DIORITE_MORTAR)        return new ItemStack(ModItems.DIORITE_PESTLE);
    if (block == ModBlocks.ENDSTONE_MORTAR)       return new ItemStack(ModItems.ENDSTONE_PESTLE);
    if (block == ModBlocks.GRANITE_MORTAR)        return new ItemStack(ModItems.GRANITE_PESTLE);
    if (block == ModBlocks.OBSIDIAN_MORTAR)       return new ItemStack(ModItems.OBSIDIAN_PESTLE);
    if (block == ModBlocks.PRISMARINE_MORTAR)     return new ItemStack(ModItems.PRISMARINE_PESTLE);
    if (block == ModBlocks.QUARTZ_MORTAR)         return new ItemStack(ModItems.QUARTZ_PESTLE);
    if (block == ModBlocks.STONE_MORTAR)          return new ItemStack(ModItems.STONE_PESTLE);
    if (block == ModBlocks.TUFF_MORTAR)           return new ItemStack(ModItems.TUFF_PESTLE);
    return new ItemStack(ModItems.STONE_PESTLE);
  }

  private void applyRotation(MatrixStack matrices, Direction facing) {
    switch (facing) {
      case SOUTH -> matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180));
      case WEST  -> matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(90));
      case EAST  -> matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(270));
      default    -> {}
    }
  }
}