package com.fae_feather.witchs_feast.datagen;

import com.google.gson.JsonObject;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;


public record CustomRecipeProvider(Identifier id, RecipeSerializer<?> serializer, JsonObject json)
    implements RecipeJsonProvider {

  @Override
  public void serialize(JsonObject out) {
    json.entrySet().forEach(entry -> out.add(entry.getKey(), entry.getValue()));
  }

  @Override
  public RecipeSerializer<?> getSerializer() {
    return serializer;
  }

  @Override
  public Identifier getRecipeId() {
    return id;
  }

  @Nullable
  @Override
  public JsonObject toAdvancementJson() {
    return null;
  }

  @Nullable
  @Override
  public Identifier getAdvancementId() {
    return null;
  }
}