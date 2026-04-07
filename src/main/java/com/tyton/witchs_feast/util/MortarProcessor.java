package com.tyton.witchs_feast.util;

import com.tyton.witchs_feast.WitchsFeast;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.Recipe;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;
import vazkii.patchouli.api.IComponentProcessor;
import vazkii.patchouli.api.IVariable;
import vazkii.patchouli.api.IVariableProvider;

public class MortarProcessor implements IComponentProcessor {
  private Recipe<?> recipe;

  @Override
  public void setup(World world, IVariableProvider variables) {
    String recipeId = variables.get("recipe").asString();
    Identifier id = new Identifier(recipeId);

    this.recipe = world.getRecipeManager()
        .get(id)
        .orElse(null);

    if (this.recipe == null) {
      WitchsFeast.LOGGER.error("[WitchsFeast] Critical: Recipe NOT found in Client Manager: " + recipeId);
    }
  }

  @Override
  public IVariable process(World world, String key) {
    if (recipe == null) return null;

    if (key.startsWith("input")) {
      try {
        int index = Integer.parseInt(key.substring(5));
        if (index < recipe.getIngredients().size()) {
          // Return matching stacks array so it cycles if multiple items match
          return IVariable.from(recipe.getIngredients().get(index).getMatchingStacks());
        }
      } catch (NumberFormatException ignored) {}
    }

    if (key.equals("result")) {
      ItemStack outputStack = recipe.getOutput(world.getRegistryManager());
      return IVariable.from(net.minecraft.registry.Registries.ITEM.getId(outputStack.getItem()).toString());
    }
    return null;
  }
}