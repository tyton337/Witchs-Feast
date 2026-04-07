package com.tyton.witchs_feast.datagen;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

public record ConditionalDummyProvider(Identifier id, RecipeJsonProvider original) implements RecipeJsonProvider {
  @Override
  public void serialize(JsonObject json) {
    // First, let the original builder serialize its data
    original.serialize(json);

    // Now, inject the "Never Load" condition
    JsonArray conditions = new JsonArray();
    JsonObject condition = new JsonObject();
    condition.addProperty("condition", "fabric:all_mods_loaded");
    JsonArray values = new JsonArray();
    values.add("never_load_this_dummy_recipe"); // A string that will never be a mod ID
    condition.add("values", values);
    conditions.add(condition);

    json.add("fabric:load_conditions", conditions);
  }

  @Override
  public Identifier getRecipeId() { return id; }
  @Override
  public RecipeSerializer<?> getSerializer() { return original.getSerializer(); }
  @Nullable
  @Override public JsonObject toAdvancementJson() { return null; }
  @Nullable @Override public Identifier getAdvancementId() { return null; }
}
