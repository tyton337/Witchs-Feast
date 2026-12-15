package com.fae_feather.witchs_feast.world;

import com.fae_feather.witchs_feast.WitchsFeast;
import com.fae_feather.witchs_feast.block.ModBlocks;
import net.minecraft.block.BlockState;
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

import java.util.ArrayList;
import java.util.List;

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

  private static final BlockPos BELOW = new BlockPos(0, -1, 0);
  private static final BlockPos ABOVE = new BlockPos(0, 1, 0);

  public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> context) {
    register(context, FAR_REALM_FERN_KEY, Feature.FLOWER,
        patch(8, 8, ModBlocks.FAR_REALM_FERN.getDefaultState(),
            BlockPredicate.matchingBlocks(BELOW, Blocks.END_STONE)));

    register(context, FAIRYBLOSSOM_KEY, Feature.FLOWER,
        patch(8, 8, ModBlocks.FAIRYBLOSSOM.getDefaultState()));

    register(context, NETHERTHORN_KEY, Feature.FLOWER,
        patch(8, 8, ModBlocks.NETHERTHORN.getDefaultState(),
            BlockPredicate.matchingBlocks(BELOW, Blocks.NETHERRACK)));

    register(context, SKULKBUD_KEY, Feature.FLOWER,
        patch(32, 6, ModBlocks.SKULKBUD.getDefaultState(),
            BlockPredicate.matchingBlocks(ABOVE, Blocks.AIR),
            BlockPredicate.matchingBlocks(BELOW, Blocks.DEEPSLATE, Blocks.SCULK)));

    register(context, CLOUDTOP_HEDGE_KEY, Feature.FLOWER,
        patch(8, 8, ModBlocks.CLOUDTOP_HEDGE.getDefaultState()));

    register(context, RIMESTAR_KEY, Feature.FLOWER,
        new RandomPatchFeatureConfig(8, 8, 2,
            PlacedFeatures.createEntry(
                Feature.SIMPLE_BLOCK,
                new SimpleBlockFeatureConfig(BlockStateProvider.of(ModBlocks.RIMESTAR)),
                BlockPredicate.anyOf(
                    BlockPredicate.IS_AIR,
                    BlockPredicate.matchingBlocks(Blocks.POWDER_SNOW)))));

    register(context, CRYSTAL_CLUSTER_KEY, Feature.FLOWER,
        patch(8, 8, ModBlocks.CRYSTAL_CLUSTER.getDefaultState()));

    register(context, WITCHES_TONGUE_KEY, Feature.FLOWER,
        patch(8, 8, ModBlocks.WITCHES_TONGUE.getDefaultState()));

    register(context, SIRENS_LURE_KEY, Feature.FLOWER,
        new RandomPatchFeatureConfig(8, 8, 2,
            PlacedFeatures.createEntry(
                Feature.SIMPLE_BLOCK,
                new SimpleBlockFeatureConfig(BlockStateProvider.of(
                    ModBlocks.SIRENS_LURE.getDefaultState().with(Properties.WATERLOGGED, true))),
                BlockPredicate.allOf(
                    BlockPredicate.matchingBlocks(Blocks.WATER),
                    BlockPredicate.matchingBlocks(BELOW, Blocks.SAND, Blocks.GRAVEL, Blocks.DIRT)))));

    register(context, CORPSE_GRACE_KEY, Feature.FLOWER,
        patch(8, 8, ModBlocks.CORPSE_GRACE.getDefaultState(),
            BlockPredicate.matchingBlocks(BELOW, Blocks.SOUL_SAND, Blocks.SOUL_SOIL)));
  }

  private static RandomPatchFeatureConfig patch(int tries, int spread, BlockState plant, BlockPredicate... also) {
    List<BlockPredicate> conditions = new ArrayList<>();
    conditions.add(BlockPredicate.IS_AIR);
    conditions.addAll(List.of(also));
    return new RandomPatchFeatureConfig(tries, spread, 2,
        PlacedFeatures.createEntry(
            Feature.SIMPLE_BLOCK,
            new SimpleBlockFeatureConfig(BlockStateProvider.of(plant)),
            BlockPredicate.allOf(conditions)));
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