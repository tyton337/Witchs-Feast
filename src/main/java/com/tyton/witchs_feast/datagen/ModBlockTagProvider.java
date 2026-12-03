package com.tyton.witchs_feast.datagen;

import com.tyton.witchs_feast.block.ModBlockGroups;
import com.tyton.witchs_feast.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {
  public ModBlockTagProvider(FabricDataOutput output,
                             CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
    super(output, registriesFuture);
  }

  @Override
  protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
    // Ranges, mortars and the pot copy stone, which needs a pickaxe to drop anything
    for (Block block : ModBlockGroups.COOKING_RANGES) getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE).add(block);
    for (Block block : ModBlockGroups.MORTARS) getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE).add(block);
    getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE).add(ModBlocks.COOKING_POT);

    // Cutting boards copy planks, mixing bowls copy clay
    for (Block block : ModBlockGroups.CUTTING_BOARDS) getOrCreateTagBuilder(BlockTags.AXE_MINEABLE).add(block);
    for (Block block : ModBlockGroups.MIXING_BOWLS) getOrCreateTagBuilder(BlockTags.SHOVEL_MINEABLE).add(block);
  }
}