package com.tyton.witchs_feast.datagen;

import com.google.gson.JsonObject;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

public record CustomRecipeProvider(Identifier id, JsonObject json) implements RecipeJsonProvider {
  @Override
  public void serialize(JsonObject json) {
    this.json.entrySet().forEach(entry -> {
      if (!entry.getKey().equals("type")) {
        json.add(entry.getKey(), entry.getValue());
      }
    });
  }

  @Override
  public RecipeSerializer<?> getSerializer() {
    Identifier typeId = new Identifier(json.get("type").getAsString());
    return Registries.RECIPE_SERIALIZER.get(typeId);
  }

  @Override
  public Identifier getRecipeId() { return id; }

  @Nullable
  @Override public JsonObject toAdvancementJson() { return null; }
  @Nullable @Override public Identifier getAdvancementId() { return null; }
}