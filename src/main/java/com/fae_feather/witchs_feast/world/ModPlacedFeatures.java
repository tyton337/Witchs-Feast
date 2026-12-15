package com.fae_feather.witchs_feast.world;

import com.fae_feather.witchs_feast.WitchsFeast;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.world.Heightmap;
import net.minecraft.world.gen.YOffset;
import net.minecraft.world.gen.blockpredicate.BlockPredicate;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.PlacedFeature;
import net.minecraft.world.gen.placementmodifier.*;

import java.util.List;

public class ModPlacedFeatures {
  public static final RegistryKey<PlacedFeature> FAR_REALM_FERN_PLACED_KEY = registerKey("far_realm_fern_placed");
  public static final RegistryKey<PlacedFeature> FAIRYBLOSSOM_PLACED_KEY = registerKey("fairyblossom_placed");
  public static final RegistryKey<PlacedFeature> NETHERTHORN_PLACED_KEY = registerKey("netherthorn_placed");
  public static final RegistryKey<PlacedFeature> SKULKBUD_PLACED_KEY = registerKey("skulkbud_placed");
  public static final RegistryKey<PlacedFeature> CLOUDTOP_HEDGE_PLACED_KEY = registerKey("cloudtop_hedge_placed");
  public static final RegistryKey<PlacedFeature> RIMESTAR_PLACED_KEY = registerKey("rimestar_placed");
  public static final RegistryKey<PlacedFeature> CRYSTAL_CLUSTER_PLACED_KEY = registerKey("crystal_cluster_placed");
  public static final RegistryKey<PlacedFeature> WITCHES_TONGUE_PLACED_KEY = registerKey("witches_tongue_placed");
  public static final RegistryKey<PlacedFeature> SIRENS_LURE_PLACED_KEY = registerKey("sirens_lure_placed");
  public static final RegistryKey<PlacedFeature> CORPSE_GRACE_PLACED_KEY = registerKey("corpse_grace_placed");

  public static void bootstrap(Registerable<PlacedFeature> context) {
    var configuredFeatureRegistryEntryLookup = context.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE);

    register(context, FAR_REALM_FERN_PLACED_KEY,
        configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.FAR_REALM_FERN_KEY),
        List.of(
            RarityFilterPlacementModifier.of(5),
            SquarePlacementModifier.of(),
            HeightmapPlacementModifier.of(Heightmap.Type.MOTION_BLOCKING),
            BiomePlacementModifier.of()
        ));

    register(context, FAIRYBLOSSOM_PLACED_KEY,
        configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.FAIRYBLOSSOM_KEY),
        List.of(
            RarityFilterPlacementModifier.of(5),
            SquarePlacementModifier.of(),
            HeightmapPlacementModifier.of(Heightmap.Type.MOTION_BLOCKING),
            BiomePlacementModifier.of()
        ));

    register(context, NETHERTHORN_PLACED_KEY,
        configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.NETHERTHORN_KEY),
        List.of(
            RarityFilterPlacementModifier.of(5),
            SquarePlacementModifier.of(),
            HeightRangePlacementModifier.uniform(YOffset.fixed(30), YOffset.fixed(80)),
            BiomePlacementModifier.of()
        ));

    register(context, SKULKBUD_PLACED_KEY,
        configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.SKULKBUD_KEY),
        List.of(
            RarityFilterPlacementModifier.of(5),
            SquarePlacementModifier.of(),
            HeightRangePlacementModifier.uniform(YOffset.fixed(-64), YOffset.fixed(-30)),
            BiomePlacementModifier.of()
        ));

    register(context, CLOUDTOP_HEDGE_PLACED_KEY,
        configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.CLOUDTOP_HEDGE_KEY),
        List.of(
            RarityFilterPlacementModifier.of(5),
            SquarePlacementModifier.of(),
            HeightmapPlacementModifier.of(Heightmap.Type.MOTION_BLOCKING),
            BiomePlacementModifier.of()
        ));

    register(context, RIMESTAR_PLACED_KEY,
        configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.RIMESTAR_KEY),
        List.of(
            RarityFilterPlacementModifier.of(5),
            SquarePlacementModifier.of(),
            HeightmapPlacementModifier.of(Heightmap.Type.MOTION_BLOCKING),
            BiomePlacementModifier.of()
        ));

    register(context, CRYSTAL_CLUSTER_PLACED_KEY,
        configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.CRYSTAL_CLUSTER_KEY),
        List.of(
            CountPlacementModifier.of(6),
            SquarePlacementModifier.of(),
            HeightRangePlacementModifier.uniform(YOffset.getBottom(), YOffset.fixed(64)),
            EnvironmentScanPlacementModifier.of(Direction.DOWN, BlockPredicate.solid(), BlockPredicate.IS_AIR, 12),
            RandomOffsetPlacementModifier.vertically(ConstantIntProvider.create(1)),
            BiomePlacementModifier.of()
        ));

    register(context, WITCHES_TONGUE_PLACED_KEY,
        configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.WITCHES_TONGUE_KEY),
        List.of(
            RarityFilterPlacementModifier.of(5),
            SquarePlacementModifier.of(),
            HeightmapPlacementModifier.of(Heightmap.Type.MOTION_BLOCKING),
            BiomePlacementModifier.of()
        ));

    register(context, SIRENS_LURE_PLACED_KEY,
        configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.SIRENS_LURE_KEY),
        List.of(
            RarityFilterPlacementModifier.of(5),
            SquarePlacementModifier.of(),
            HeightmapPlacementModifier.of(Heightmap.Type.OCEAN_FLOOR_WG),
            BiomePlacementModifier.of()
        ));

    register(context, CORPSE_GRACE_PLACED_KEY,
        configuredFeatureRegistryEntryLookup.getOrThrow(ModConfiguredFeatures.CORPSE_GRACE_KEY),
        List.of(
            RarityFilterPlacementModifier.of(5),
            SquarePlacementModifier.of(),
            HeightRangePlacementModifier.uniform(YOffset.fixed(30), YOffset.fixed(80)),
            BiomePlacementModifier.of()
        ));
  }

  public static RegistryKey<PlacedFeature> registerKey(String name) {
    return RegistryKey.of(RegistryKeys.PLACED_FEATURE, new Identifier(WitchsFeast.MOD_ID, name));
  }

  private static void register(Registerable<PlacedFeature> context, RegistryKey<PlacedFeature> key,
                               RegistryEntry<ConfiguredFeature<?, ?>> configuration,
                               List<PlacementModifier> modifiers) {
    context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
  }
}
