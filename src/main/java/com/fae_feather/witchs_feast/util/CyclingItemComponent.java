package com.fae_feather.witchs_feast.util;

import com.fae_feather.witchs_feast.WitchsFeast;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.Item;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import vazkii.patchouli.api.IComponentRenderContext;
import vazkii.patchouli.api.ICustomComponent;
import vazkii.patchouli.api.IVariable;
import vazkii.patchouli.client.base.ClientAdvancements;

import java.util.ArrayList;
import java.util.List;
import java.util.function.UnaryOperator;


public class CyclingItemComponent implements ICustomComponent {
  public String items = "";

  private transient int x, y;
  private transient List<Item> allItems = List.of();
  private transient List<Item> shownItems = List.of();
  private transient Ingredient ingredient = Ingredient.EMPTY;

  @Override
  public void onVariablesAvailable(UnaryOperator<IVariable> lookup) {
    String resolved = lookup.apply(IVariable.wrap(items)).asString("");
    List<Item> found = new ArrayList<>();
    for (String part : resolved.split(",")) {
      String s = part.trim();
      if (s.isEmpty()) continue;
      Identifier id = Identifier.tryParse(s);
      if (id != null && Registries.ITEM.containsId(id)) {
        found.add(Registries.ITEM.get(id));
      } else {
        WitchsFeast.LOGGER.warn("CyclingItemComponent: unknown item '{}'", s);
      }
    }
    allItems = List.copyOf(found);
    shownItems = List.of();
    ingredient = Ingredient.EMPTY;
  }

  /**
   * Herbs (fresh, dried or ground) stay out of the cycle until the player has found that herb, matching
   * the herb pages, which unlock with the same herb_unlocks advancements.
   */
  private void refreshShownItems() {
    List<Item> shown = new ArrayList<>(allItems.size());
    for (Item item : allItems) {
      String herb = HerbUtil.herbOf(item);
      if (herb == null || ClientAdvancements.hasDone(HerbUtil.bookUnlockId(herb).toString())) shown.add(item);
    }
    if (!shown.equals(shownItems)) {
      shownItems = shown;
      ingredient = shown.isEmpty() ? Ingredient.EMPTY : Ingredient.ofItems(shown.toArray(new Item[0]));
    }
  }

  @Override
  public void build(int componentX, int componentY, int pageNum) {
    x = componentX;
    y = componentY;
  }

  @Override
  public void render(DrawContext graphics, IComponentRenderContext context, float pticks, int mouseX, int mouseY) {
    refreshShownItems();
    if (!ingredient.isEmpty()) {
      context.renderIngredient(graphics, x, y, mouseX, mouseY, ingredient);
    }
  }
}