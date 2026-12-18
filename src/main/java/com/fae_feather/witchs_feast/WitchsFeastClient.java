package com.fae_feather.witchs_feast;

import com.fae_feather.witchs_feast.block.ModBlockGroups;
import com.fae_feather.witchs_feast.block.ModBlocks;
import com.fae_feather.witchs_feast.block.entity.ModBlockEntities;
import com.fae_feather.witchs_feast.block.entity.renderer.*;
import com.fae_feather.witchs_feast.client.WitchArmor;
import com.fae_feather.witchs_feast.item.ModItems;
import com.fae_feather.witchs_feast.screen.*;
import com.fae_feather.witchs_feast.util.HerbUtil;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockEntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.block.Block;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactories;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourceType;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;

public class WitchsFeastClient implements ClientModInitializer {
  private static WitchArmor witchArmorModel;

  @Override
  public void onInitializeClient() {
    ModelLoadingPlugin.register(context ->
        context.addModels(HerbUtil.rackModelIds()));
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.CELERY_CROP, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.GARLIC_CROP, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.HOT_PEPPER_CROP, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.LETTUCE_CROP, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.ONION_CROP, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.PARSNIP_CROP, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.STRAWBERRY_CROP, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.TOMATO_CROP, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.BLACK_BRICK_COOKING_RANGE, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.RED_BRICK_COOKING_RANGE, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.SAND_BRICK_COOKING_RANGE, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.STONE_BRICK_COOKING_RANGE, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.WHITE_BRICK_COOKING_RANGE, RenderLayer.getCutout());

    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.COOKING_POT, RenderLayer.getCutout());
    for (Block rack : ModBlockGroups.DRYING_RACKS) BlockRenderLayerMap.INSTANCE.putBlock(rack, RenderLayer.getCutout());
    for (Block rack : ModBlockGroups.SPICE_RACKS)
      BlockRenderLayerMap.INSTANCE.putBlock(rack, RenderLayer.getTranslucent());

    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.BLACK_MIXING_BOWL, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.BLUE_MIXING_BOWL, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.BROWN_MIXING_BOWL, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.CLAY_MIXING_BOWL, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.CYAN_MIXING_BOWL, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.GRAY_MIXING_BOWL, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.GREEN_MIXING_BOWL, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.LIGHT_BLUE_MIXING_BOWL, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.LIGHT_GRAY_MIXING_BOWL, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.LIME_MIXING_BOWL, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.MAGENTA_MIXING_BOWL, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.ORANGE_MIXING_BOWL, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.PINK_MIXING_BOWL, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.PURPLE_MIXING_BOWL, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.RED_MIXING_BOWL, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.WHITE_MIXING_BOWL, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.YELLOW_MIXING_BOWL, RenderLayer.getCutout());

    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.ANDESITE_MORTAR, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.BASALT_MORTAR, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.BLACKSTONE_MORTAR, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.DARK_PRISMARINE_MORTAR, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.DEEPSLATE_MORTAR, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.DIORITE_MORTAR, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.ENDSTONE_MORTAR, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.GRANITE_MORTAR, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.OBSIDIAN_MORTAR, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.PRISMARINE_MORTAR, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.QUARTZ_MORTAR, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.STONE_MORTAR, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.TUFF_MORTAR, RenderLayer.getCutout());


    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.FAR_REALM_FERN, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.POTTED_FAR_REALM_FERN, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.FAIRYBLOSSOM, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.POTTED_FAIRYBLOSSOM, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.NETHERTHORN, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.POTTED_NETHERTHORN, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.SKULKBUD, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.POTTED_SKULKBUD, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.CLOUDTOP_HEDGE, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.POTTED_CLOUDTOP_HEDGE, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.RIMESTAR, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.POTTED_RIMESTAR, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.CRYSTAL_CLUSTER, RenderLayer.getTranslucent());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.POTTED_CRYSTAL_CLUSTER, RenderLayer.getTranslucent());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.WITCHES_TONGUE, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.POTTED_WITCHES_TONGUE, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.SIRENS_LURE, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.POTTED_SIRENS_LURE, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.CORPSE_GRACE, RenderLayer.getCutout());
    BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.POTTED_CORPSE_GRACE, RenderLayer.getCutout());

    BlockEntityRendererFactories.register(ModBlockEntities.ACACIA_CUTTING_BOARD_BLOCK_ENTITY,
        CuttingBoardBlockEntityRenderer::new);
    BlockEntityRendererFactories.register(ModBlockEntities.BAMBOO_CUTTING_BOARD_BLOCK_ENTITY,
        CuttingBoardBlockEntityRenderer::new);
    BlockEntityRendererFactories.register(ModBlockEntities.BIRCH_CUTTING_BOARD_BLOCK_ENTITY,
        CuttingBoardBlockEntityRenderer::new);
    BlockEntityRendererFactories.register(ModBlockEntities.CHERRY_CUTTING_BOARD_BLOCK_ENTITY,
        CuttingBoardBlockEntityRenderer::new);
    BlockEntityRendererFactories.register(ModBlockEntities.CRIMSON_CUTTING_BOARD_BLOCK_ENTITY,
        CuttingBoardBlockEntityRenderer::new);
    BlockEntityRendererFactories.register(ModBlockEntities.DARK_OAK_CUTTING_BOARD_BLOCK_ENTITY,
        CuttingBoardBlockEntityRenderer::new);
    BlockEntityRendererFactories.register(ModBlockEntities.JUNGLE_CUTTING_BOARD_BLOCK_ENTITY,
        CuttingBoardBlockEntityRenderer::new);
    BlockEntityRendererFactories.register(ModBlockEntities.MANGROVE_CUTTING_BOARD_BLOCK_ENTITY,
        CuttingBoardBlockEntityRenderer::new);
    BlockEntityRendererFactories.register(ModBlockEntities.OAK_CUTTING_BOARD_BLOCK_ENTITY,
        CuttingBoardBlockEntityRenderer::new);
    BlockEntityRendererFactories.register(ModBlockEntities.SPRUCE_CUTTING_BOARD_BLOCK_ENTITY,
        CuttingBoardBlockEntityRenderer::new);
    BlockEntityRendererFactories.register(ModBlockEntities.WARPED_CUTTING_BOARD_BLOCK_ENTITY,
        CuttingBoardBlockEntityRenderer::new);
    BlockEntityRendererFactories.register(ModBlockEntities.MIXING_BOWL_BLOCK_ENTITY,
        MixingBowlBlockEntityRenderer::new);
    BlockEntityRendererFactories.register(ModBlockEntities.MORTAR_BLOCK_ENTITY, MortarBlockEntityRenderer::new);
    BlockEntityRendererFactories.register(ModBlockEntities.SPICE_RACK_BLOCK_ENTITY,
        SpiceRackBlockEntityRenderer::new);
    BlockEntityRendererFactories.register(ModBlockEntities.DRYING_RACK_BLOCK_ENTITY,
        DryingRackBlockEntityRenderer::new);

    HandledScreens.register(ModScreenHandlers.COOKING_RANGE_SCREEN_HANDLER, CookingRangeScreen::new);
    HandledScreens.register(ModScreenHandlers.CUTTING_BOARD_SCREEN_HANDLER, CuttingBoardScreen::new);
    HandledScreens.register(ModScreenHandlers.MORTAR_SCREEN_HANDLER, MortarScreen::new);
    HandledScreens.register(ModScreenHandlers.COOKING_POT_SCREEN_HANDLER, CookingPotScreen::new);
    HandledScreens.register(ModScreenHandlers.MIXING_BOWL_SCREEN_HANDLER, MixingBowlScreen::new);
    HandledScreens.register(ModScreenHandlers.DRYING_RACK_SCREEN_HANDLER, DryingRackScreen::new);
    HandledScreens.register(ModScreenHandlers.SPICE_RACK_SCREEN_HANDLER, SpiceRackScreen::new);

    BlockEntityRendererRegistry.register(ModBlockEntities.COOKING_RANGE_BLOCK_ENTITY,
        CookingRangeBlockEntityRenderer::new);
    BlockEntityRendererRegistry.register(ModBlockEntities.COOKING_POT_BLOCK_ENTITY, CookingPotBlockEntityRenderer::new);

    ResourceManagerHelper.get(ResourceType.CLIENT_RESOURCES).registerReloadListener(
        new SimpleSynchronousResourceReloadListener() {
          @Override
          public Identifier getFabricId() {
            return new Identifier(WitchsFeast.MOD_ID, "armor_models");
          }

          @Override
          public void reload(ResourceManager manager) {
            witchArmorModel = null;
          }
        });

    EntityModelLayerRegistry.registerModelLayer(WitchArmor.LAYER_LOCATION, WitchArmor::getTexturedModelData);
    for (DyeColor color : DyeColor.values()) {
      Identifier texture = WitchArmor.texture(color);
      ArmorRenderer.register((matrices, vertexConsumers, stack, entity, slot, light, contextModel) -> {
        if (witchArmorModel == null) {
          witchArmorModel = new WitchArmor(
              MinecraftClient.getInstance().getEntityModelLoader().getModelPart(WitchArmor.LAYER_LOCATION));
        }

        contextModel.copyBipedStateTo(witchArmorModel);
        witchArmorModel.setVisibleFor(slot);

        ArmorRenderer.renderPart(matrices, vertexConsumers, light, stack, witchArmorModel, texture);
      }, ModItems.witchsRaiments(color).toArray(new Item[0]));
    }
  }
}