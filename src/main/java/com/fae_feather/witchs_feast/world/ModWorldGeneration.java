package com.fae_feather.witchs_feast.world;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.gen.GenerationStep;

public class ModWorldGeneration {
  public static void generateModWorldGen() {
    generateFlowers();
  }

  private static void generateFlowers() {
    BiomeModifications.addFeature(
        BiomeSelectors.includeByKey(BiomeKeys.END_MIDLANDS),
        GenerationStep.Feature.TOP_LAYER_MODIFICATION,
        ModPlacedFeatures.FAR_REALM_FERN_PLACED_KEY
    );

    BiomeModifications.addFeature(
        BiomeSelectors.includeByKey(BiomeKeys.DARK_FOREST),
        GenerationStep.Feature.VEGETAL_DECORATION,
        ModPlacedFeatures.FAIRYBLOSSOM_PLACED_KEY
    );

    BiomeModifications.addFeature(
        BiomeSelectors.includeByKey(BiomeKeys.NETHER_WASTES),
        GenerationStep.Feature.VEGETAL_DECORATION,
        ModPlacedFeatures.NETHERTHORN_PLACED_KEY
    );

    BiomeModifications.addFeature(
        BiomeSelectors.includeByKey(BiomeKeys.DEEP_DARK),
        GenerationStep.Feature.UNDERGROUND_DECORATION,
        ModPlacedFeatures.SKULKBUD_PLACED_KEY
    );

    BiomeModifications.addFeature(
        BiomeSelectors.includeByKey(BiomeKeys.WINDSWEPT_HILLS, BiomeKeys.WINDSWEPT_GRAVELLY_HILLS),
        GenerationStep.Feature.VEGETAL_DECORATION,
        ModPlacedFeatures.CLOUDTOP_HEDGE_PLACED_KEY
    );

    BiomeModifications.addFeature(
        BiomeSelectors.includeByKey(BiomeKeys.FROZEN_PEAKS),
        GenerationStep.Feature.VEGETAL_DECORATION,
        ModPlacedFeatures.RIMESTAR_PLACED_KEY
    );

    BiomeModifications.addFeature(
        BiomeSelectors.includeByKey(BiomeKeys.LUSH_CAVES),
        GenerationStep.Feature.VEGETAL_DECORATION,
        ModPlacedFeatures.CRYSTAL_CLUSTER_PLACED_KEY
    );

    BiomeModifications.addFeature(
        BiomeSelectors.includeByKey(BiomeKeys.SWAMP, BiomeKeys.MANGROVE_SWAMP),
        GenerationStep.Feature.VEGETAL_DECORATION,
        ModPlacedFeatures.WITCHES_TONGUE_PLACED_KEY
    );

    BiomeModifications.addFeature(
        BiomeSelectors.includeByKey(
            BiomeKeys.DEEP_OCEAN,
            BiomeKeys.DEEP_LUKEWARM_OCEAN,
            BiomeKeys.DEEP_COLD_OCEAN,
            BiomeKeys.DEEP_FROZEN_OCEAN
        ),
        GenerationStep.Feature.VEGETAL_DECORATION,
        ModPlacedFeatures.SIRENS_LURE_PLACED_KEY
    );

    BiomeModifications.addFeature(
        BiomeSelectors.includeByKey(BiomeKeys.SOUL_SAND_VALLEY),
        GenerationStep.Feature.VEGETAL_DECORATION,
        ModPlacedFeatures.CORPSE_GRACE_PLACED_KEY
    );

  }
}
