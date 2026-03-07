package com.tyton.witchs_feast;

import com.tyton.witchs_feast.block.ModBlocks;
import com.tyton.witchs_feast.block.entity.ModBlockEntities;
import com.tyton.witchs_feast.block.entity.renderer.CuttingBoardBlockEntityRenderer;
import com.tyton.witchs_feast.block.entity.renderer.MortarBlockEntityRenderer;
import com.tyton.witchs_feast.screen.CookingRangeScreen;
import com.tyton.witchs_feast.screen.CuttingBoardScreen;
import com.tyton.witchs_feast.screen.ModScreenHandlers;
import com.tyton.witchs_feast.screen.MortarScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactories;

public class WitchsFeastClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.CELERY_CROP, RenderLayer.getCutout());
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.HOT_PEPPER_CROP, RenderLayer.getCutout());
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.LETTUCE_CROP, RenderLayer.getCutout());
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.ONION_CROP, RenderLayer.getCutout());
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.PARSNIP_CROP, RenderLayer.getCutout());
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.STRAWBERRY_CROP, RenderLayer.getCutout());
		BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.TOMATO_CROP, RenderLayer.getCutout());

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

		BlockEntityRendererFactories.register(ModBlockEntities.ACACIA_CUTTING_BOARD_BLOCK_ENTITY, CuttingBoardBlockEntityRenderer::new);
		BlockEntityRendererFactories.register(ModBlockEntities.BAMBOO_CUTTING_BOARD_BLOCK_ENTITY, CuttingBoardBlockEntityRenderer::new);
		BlockEntityRendererFactories.register(ModBlockEntities.BIRCH_CUTTING_BOARD_BLOCK_ENTITY, CuttingBoardBlockEntityRenderer::new);
		BlockEntityRendererFactories.register(ModBlockEntities.CHERRY_CUTTING_BOARD_BLOCK_ENTITY, CuttingBoardBlockEntityRenderer::new);
		BlockEntityRendererFactories.register(ModBlockEntities.CRIMSON_CUTTING_BOARD_BLOCK_ENTITY, CuttingBoardBlockEntityRenderer::new);
		BlockEntityRendererFactories.register(ModBlockEntities.DARK_OAK_CUTTING_BOARD_BLOCK_ENTITY, CuttingBoardBlockEntityRenderer::new);
		BlockEntityRendererFactories.register(ModBlockEntities.JUNGLE_CUTTING_BOARD_BLOCK_ENTITY, CuttingBoardBlockEntityRenderer::new);
		BlockEntityRendererFactories.register(ModBlockEntities.MANGROVE_CUTTING_BOARD_BLOCK_ENTITY, CuttingBoardBlockEntityRenderer::new);
		BlockEntityRendererFactories.register(ModBlockEntities.OAK_CUTTING_BOARD_BLOCK_ENTITY, CuttingBoardBlockEntityRenderer::new);
		BlockEntityRendererFactories.register(ModBlockEntities.SPRUCE_CUTTING_BOARD_BLOCK_ENTITY, CuttingBoardBlockEntityRenderer::new);
		BlockEntityRendererFactories.register(ModBlockEntities.WARPED_CUTTING_BOARD_BLOCK_ENTITY, CuttingBoardBlockEntityRenderer::new);
		BlockEntityRendererFactories.register(ModBlockEntities.MORTAR_BLOCK_ENTITY, MortarBlockEntityRenderer::new);

		HandledScreens.register(ModScreenHandlers.COOKING_RANGE_SCREEN_HANDLER, CookingRangeScreen::new);
		HandledScreens.register(ModScreenHandlers.CUTTING_BOARD_SCREEN_HANDLER, CuttingBoardScreen::new);
		HandledScreens.register(ModScreenHandlers.MORTAR_SCREEN_HANDLER, MortarScreen::new);
	}
}