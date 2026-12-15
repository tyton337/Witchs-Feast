package com.fae_feather.witchs_feast.datagen;

public final class DatagenNames {
  private DatagenNames() {
  }

  public static String slug(String name) {
    return name.toLowerCase().replace("'", "").replace("’", "").replace(" ", "_");
  }
}