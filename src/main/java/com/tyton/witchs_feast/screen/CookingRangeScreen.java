package com.tyton.witchs_feast.screen;

import com.mojang.blaze3d.systems.RenderSystem;
import com.tyton.witchs_feast.WitchsFeast;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class CookingRangeScreen extends HandledScreen<CookingRangeScreenHandler> {
  private static final Identifier TEXTURE = new Identifier(WitchsFeast.MOD_ID, "textures/gui/cooking_range_gui.png");

  public CookingRangeScreen(CookingRangeScreenHandler handler, PlayerInventory inventory, Text title) {
    super(handler, inventory, title);
  }

  @Override
  protected void init() {
    super.init();
    titleY = 1000;
    playerInventoryTitleY = 1000;
  }

  @Override
  protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
    RenderSystem.setShader(GameRenderer::getPositionTexProgram);
    RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
    RenderSystem.setShaderTexture(0, TEXTURE);
    int x = (width - backgroundWidth) / 2;
    int y = (height - backgroundHeight) / 2;

    context.drawTexture(TEXTURE, x, y, 0, 0, backgroundWidth, backgroundHeight);

    renderProgressArrow(context, x, y);
    renderFlame(context, x, y);
  }

  private void renderProgressArrow(DrawContext context, int x, int y) {
    if(handler.isCrafting()) {
      context.drawTexture(TEXTURE, x + 81, y + 18, 176, 0, handler.getScaledProgress(), 16);
    }
  }

  private void renderFlame(DrawContext context, int x, int y) {
    if (handler.isBurning()) {
      int k = getScaledBurnTime(); // Should return 0-13 pixels

      // We draw the lit flame by cropping it from the top
      // x + 84, y + 41: Your requested coordinates
      // 176, 12 - k: The UV coordinates on your texture (usually 176, 0)
      context.drawTexture(TEXTURE,
          x + 84,           // GUI X
          y + 41 + 12 - k,  // GUI Y (Moves up as it fills)
          198,              // Texture U
          12 - k,           // Texture V
          14,               // Width
          k + 1             // Height
      );
    }
  }

  private int getScaledBurnTime() {
    int burnTime = this.handler.getBurnTime();
    int maxBurnTime = this.handler.getMaxBurnTime();
    int pixels = 13; // Height of the flame texture in pixels

    if (maxBurnTime != 0 && burnTime != 0) {
      // Multiply by pixels first to avoid integer division rounding to zero
      return burnTime * pixels / maxBurnTime;
    }
    return 0;
  }

  @Override
  public void render(DrawContext context, int mouseX, int mouseY, float delta) {
    renderBackground(context);
    super.render(context, mouseX, mouseY, delta);
    drawMouseoverTooltip(context, mouseX, mouseY);
  }
}
