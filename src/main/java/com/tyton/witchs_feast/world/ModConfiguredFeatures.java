package com.tyton.witchs_feast.world;

import com.tyton.witchs_feast.WitchsFeast;
import com.tyton.witchs_feast.block.ModBlocks;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.gen.blockpredicate.BlockPredicate;
import net.minecraft.world.gen.feature.*;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;

public class ModConfiguredFeatures {
  public static final RegistryKey<ConfiguredFeature<?, ?>> FAR_REALM_FERN_KEY = registerKey("far_realm_fern");
  public static final RegistryKey<ConfiguredFeature<?, ?>> FAIRYBLOSSOM_KEY = registerKey("fairyblossom");
  public static final RegistryKey<ConfiguredFeature<?, ?>> NETHERTHORN_KEY = registerKey("netherthorn");
  public static final RegistryKey<ConfiguredFeature<?, ?>> SKULKBUD_KEY = registerKey("skulkbud");
  public static final RegistryKey<ConfiguredFeature<?, ?>> CLOUDTOP_HEDGE_KEY = registerKey("cloudtop_hedge");
  public static final RegistryKey<ConfiguredFeature<?, ?>> RIMESTAR_KEY = registerKey("rimestar");
  public static final RegistryKey<ConfiguredFeature<?, ?>> CRYSTAL_CLUSTER_KEY = registerKey("crystal_cluster");
  public static final RegistryKey<ConfiguredFeature<?, ?>> WITCHES_TONGUE_KEY = registerKey("witches_tongue");
  public static final RegistryKey<ConfiguredFeature<?, ?>> SIRENS_LURE_KEY = registerKey("sirens_lure");
  public static final RegistryKey<ConfiguredFeature<?, ?>> CORPSE_GRACE_KEY = registerKey("corpse_grace");

  public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> context) {
    register(context, FAR_REALM_FERN_KEY, Feature.FLOWER,
        new RandomPatchFeatureConfig(8, 8, 2,
            PlacedFeatures.createEntry(
                Feature.SIMPLE_BLOCK,
                new SimpleBlockFeatureConfig(BlockStateProvider.of(ModBlocks.FAR_REALM_FERN)),
                BlockPredicate.matchingBlocks(new BlockPos(0, -1, 0), Blocks.END_STONE)
            )
        )
    );

    register(context, FAIRYBLOSSOM_KEY, Feature.FLOWER,
        new RandomPatchFeatureConfig(8, 8, 2,
            PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK,
                new SimpleBlockFeatureConfig(BlockStateProvider.of(ModBlocks.FAIRYBLOSSOM)))));

    register(context, NETHERTHORN_KEY, Feature.FLOWER,
        new RandomPatchFeatureConfig(8, 8, 2,
            PlacedFeatures.createEntry(
                Feature.SIMPLE_BLOCK,
                new SimpleBlockFeatureConfig(BlockStateProvider.of(ModBlocks.NETHERTHORN)),
                BlockPredicate.matchingBlocks(new BlockPos(0, -1, 0), Blocks.NETHERRACK)
            )
        )
    );

    register(context, SKULKBUD_KEY, Feature.FLOWER,
        new RandomPatchFeatureConfig(32, 6, 2,
            PlacedFeatures.createEntry(
                Feature.SIMPLE_BLOCK,
                new SimpleBlockFeatureConfig(BlockStateProvider.of(ModBlocks.SKULKBUD)),
                // THE FIX: Check for air at current pos AND valid floor below
                BlockPredicate.allOf(
                    BlockPredicate.IS_AIR, // Current position must be empty
                    BlockPredicate.matchingBlocks(new BlockPos(0, 1, 0), Blocks.AIR),
                    BlockPredicate.matchingBlocks(new BlockPos(0, -1, 0), Blocks.DEEPSLATE, Blocks.SCULK)
                )
            )
        )
    );

    register(context, CLOUDTOP_HEDGE_KEY, Feature.FLOWER,
        new RandomPatchFeatureConfig(8, 8, 2,
            PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK,
                new SimpleBlockFeatureConfig(BlockStateProvider.of(ModBlocks.CLOUDTOP_HEDGE)))));

    register(context, RIMESTAR_KEY, Feature.FLOWER,
        new RandomPatchFeatureConfig(8, 8, 2,
            PlacedFeatures.createEntry(
                Feature.SIMPLE_BLOCK,
                new SimpleBlockFeatureConfig(BlockStateProvider.of(ModBlocks.RIMESTAR)),
                BlockPredicate.anyOf(
                    BlockPredicate.IS_AIR,
                    BlockPredicate.matchingBlocks(Blocks.POWDER_SNOW)
                )
            )
        )
    );

    register(context, CRYSTAL_CLUSTER_KEY, Feature.FLOWER,
        new RandomPatchFeatureConfig(8, 8, 2,
            PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK,
                new SimpleBlockFeatureConfig(BlockStateProvider.of(ModBlocks.CRYSTAL_CLUSTER)))));

    register(context, WITCHES_TONGUE_KEY, Feature.FLOWER,
        new RandomPatchFeatureConfig(8, 8, 2,
            PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK,
                new SimpleBlockFeatureConfig(BlockStateProvider.of(ModBlocks.WITCHES_TONGUE)))));

    register(context, SIRENS_LURE_KEY, Feature.FLOWER,
        new RandomPatchFeatureConfig(8, 8, 2,
            PlacedFeatures.createEntry(
                Feature.SIMPLE_BLOCK,
                new SimpleBlockFeatureConfig(BlockStateProvider.of(
                    ModBlocks.SIRENS_LURE.getDefaultState().with(Properties.WATERLOGGED, true))),
                BlockPredicate.matchingBlocks(new BlockPos(0, -1, 0), Blocks.SAND, Blocks.GRAVEL, Blocks.DIRT)
            )
        )
    );

    register(context, CORPSE_GRACE_KEY, Feature.FLOWER,
        new RandomPatchFeatureConfig(8, 8, 2,
            PlacedFeatures.createEntry(
                Feature.SIMPLE_BLOCK,
                new SimpleBlockFeatureConfig(BlockStateProvider.of(ModBlocks.CORPSE_GRACE)),
                BlockPredicate.matchingBlocks(new BlockPos(0, -1, 0), Blocks.SOUL_SAND, Blocks.SOUL_SOIL)
            )
        )
    );
  }

  public static RegistryKey<ConfiguredFeature<?, ?>> registerKey(String name) {
    return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, new Identifier(WitchsFeast.MOD_ID, name));
  }

  private static <FC extends FeatureConfig, F extends Feature<FC>> void register(
      Registerable<ConfiguredFeature<?, ?>> context,
      RegistryKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
    context.register(key, new ConfiguredFeature<>(feature, configuration));
  }
}
