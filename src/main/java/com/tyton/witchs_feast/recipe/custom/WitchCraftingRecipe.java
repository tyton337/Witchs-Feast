package com.tyton.witchs_feast.recipe.custom;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.recipe.*;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.JsonHelper;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.world.World;

public abstract class WitchCraftingRecipe implements Recipe<SimpleInventory> {
  protected final Identifier id;
  protected final ItemStack output;
  protected final DefaultedList<Ingredient> recipeItems;
  protected final int cookingTime;

  public WitchCraftingRecipe(Identifier id, ItemStack output, DefaultedList<Ingredient> recipeItems, int cookingTime) {
    this.id = id;
    this.output = output;
    this.recipeItems = recipeItems;
    this.cookingTime = cookingTime;
  }

  @Override
  public boolean isIgnoredInRecipeBook() {
    return true; // Prevents the game from trying to sort it into vanilla tabs
  }

  public int getCookingTime() {
    return cookingTime;
  }

  @Override
  public boolean matches(SimpleInventory inventory, World world) {
    if (world.isClient()) return false;
    // Basic shapeless logic: checks if all ingredients exist in the inventory
    RecipeMatcher matcher = new RecipeMatcher();
    int inputs = 0;
    for (int i = 0; i < inventory.size(); ++i) {
      ItemStack stack = inventory.getStack(i);
      if (!stack.isEmpty()) {
        inputs++;
        matcher.addInput(stack, 1);
      }
    }
    return inputs == this.recipeItems.size() && matcher.match(this, null);
  }

  @Override
  public ItemStack craft(SimpleInventory inventory, DynamicRegistryManager registryManager) {
    return output.copy();
  }

  @Override
  public boolean fits(int width, int height) {
    return true;
  }

  @Override
  public ItemStack getOutput(DynamicRegistryManager registryManager) {
    return output;
  }

  @Override
  public Identifier getId() {
    return id;
  }

  @Override
  public DefaultedList<Ingredient> getIngredients() {
    return recipeItems;
  }

  // We leave these abstract so the Subclasses must define them
  @Override
  public abstract RecipeSerializer<?> getSerializer();
  @Override
  public abstract RecipeType<?> getType();

  public static class Serializer<T extends WitchCraftingRecipe> implements RecipeSerializer<T> {
    private final RecipeFactory<T> factory;

    public Serializer(RecipeFactory<T> factory) {
      this.factory = factory;
    }

    @Override
    public T read(Identifier id, JsonObject json) {
      ItemStack output;
      if (json.get("result").isJsonPrimitive()) {
        output = new ItemStack(Registries.ITEM.get(new Identifier(JsonHelper.getString(json, "result"))));
      } else {
        output = ShapedRecipe.outputFromJson(JsonHelper.getObject(json, "result"));
      }

      int cookingTime = JsonHelper.getInt(json, "cookingtime", 200);
      DefaultedList<Ingredient> inputs;

      if (!json.has("ingredients")) {
        throw new com.google.gson.JsonSyntaxException("Recipe is missing the 'ingredients' key!");
      }
      if (json.get("ingredients").isJsonArray()) {
        JsonArray ingredients = JsonHelper.getArray(json, "ingredients");
        inputs = DefaultedList.ofSize(ingredients.size(), Ingredient.EMPTY);
        for (int i = 0; i < ingredients.size(); i++) {
          inputs.set(i, Ingredient.fromJson(ingredients.get(i)));
        }
      } else {
        inputs = DefaultedList.ofSize(1, Ingredient.EMPTY);
        inputs.set(0, Ingredient.fromJson(json.get("ingredients")));
      }

      return factory.create(id, output, inputs, cookingTime);
    }

    @Override
    public T read(Identifier id, PacketByteBuf buf) {
      int size = buf.readInt();
      DefaultedList<Ingredient> inputs = DefaultedList.ofSize(size, Ingredient.EMPTY);
      for (int i = 0; i < size; i++) {
        inputs.set(i, Ingredient.fromPacket(buf));
      }
      ItemStack output = buf.readItemStack();
      int cookingTime = buf.readInt(); // Read from packet
      return factory.create(id, output, inputs, cookingTime);
    }

    @Override
    public void write(PacketByteBuf buf, T recipe) {
      buf.writeInt(recipe.getIngredients().size());
      for (Ingredient ingredient : recipe.getIngredients()) {
        ingredient.write(buf);
      }
      buf.writeItemStack(recipe.output);
      buf.writeInt(recipe.cookingTime); // Write to packet
    }

    public interface RecipeFactory<T extends WitchCraftingRecipe> {
      T create(Identifier id, ItemStack output, DefaultedList<Ingredient> recipeItems, int cookingTime);
    }
  }
}