package com.fae_feather.witchs_feast.util;

import com.fae_feather.witchs_feast.WitchsFeast;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.CraftingRecipe;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.RecipeType;
import net.minecraft.recipe.ShapedRecipe;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.DefaultedList;
import vazkii.patchouli.api.IComponentRenderContext;
import vazkii.patchouli.api.ICustomComponent;
import vazkii.patchouli.api.IVariable;

import java.util.*;
import java.util.function.UnaryOperator;


public class CraftingRecipeComponent implements ICustomComponent {
  public String outputs = "";

  private transient int x, y;
  private transient List<Item> items = new ArrayList<>();
  private transient Map<Item, Optional<CraftingRecipe>> cache = new HashMap<>();
  private static final Set<Item> WARNED = new HashSet<>();

  @Override
  public void onVariablesAvailable(UnaryOperator<IVariable> lookup) {
    String resolved = lookup.apply(IVariable.wrap(outputs)).asString("");
    items = new ArrayList<>();
    cache = new HashMap<>();
    for (String part : resolved.split(",")) {
      String s = part.trim();
      if (s.isEmpty()) continue;
      Identifier id = Identifier.tryParse(s);
      if (id != null && Registries.ITEM.containsId(id)) {
        items.add(Registries.ITEM.get(id));
      } else {
        WitchsFeast.LOGGER.warn("CraftingRecipeComponent: unknown item '{}'", s);
      }
    }
  }

  @Override
  public void build(int componentX, int componentY, int pageNum) {
    x = componentX;
    y = componentY;
  }

  @Override
  public void render(DrawContext graphics, IComponentRenderContext context, float pticks, int mouseX, int mouseY) {
    if (items.isEmpty()) return;
    ClientWorld world = MinecraftClient.getInstance().world;
    if (world == null) return;

    Item item = items.get((context.getTicksInBook() / 20) % items.size());
    CraftingRecipe recipe = find(world, item);
    if (recipe == null) return;

    DefaultedList<Ingredient> ingredients = recipe.getIngredients();
    int width = recipe instanceof ShapedRecipe shaped ? shaped.getWidth() : 3;
    for (int i = 0; i < ingredients.size(); i++) {
      Ingredient ingredient = ingredients.get(i);
      if (ingredient.isEmpty()) continue;
      int col = i % width, row = i / width;
      context.renderIngredient(graphics, x + 19 * col, y + 19 * row, mouseX, mouseY, ingredient);
    }
    DynamicRegistryManager registries = world.getRegistryManager();
    ItemStack result = recipe.getOutput(registries);
    context.renderItemStack(graphics, x + 84, y + 19, mouseX, mouseY, result);
  }

  private CraftingRecipe find(ClientWorld world, Item item) {
    Optional<CraftingRecipe> cached = cache.get(item);
    if (cached != null) return cached.orElse(null);

    List<CraftingRecipe> all = world.getRecipeManager().listAllOfType(RecipeType.CRAFTING);
    if (all.isEmpty()) return null;

    DynamicRegistryManager registries = world.getRegistryManager();
    Identifier itemId = Registries.ITEM.getId(item);
    CraftingRecipe fallback = null;
    for (CraftingRecipe candidate : all) {
      if (!candidate.getOutput(registries).isOf(item)) continue;
      if (candidate.getId().equals(itemId)) {
        cache.put(item, Optional.of(candidate));
        return candidate;
      }
      if (fallback == null) fallback = candidate;
    }
    if (fallback != null) {
      cache.put(item, Optional.of(fallback));
      return fallback;
    }
    cache.put(item, Optional.empty());
    if (WARNED.add(item)) {
      WitchsFeast.LOGGER.warn("CraftingRecipeComponent: no crafting recipe found that makes {}",
          Registries.ITEM.getId(item));
    }
    return null;
  }
}