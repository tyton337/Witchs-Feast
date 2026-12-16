package com.fae_feather.witchs_feast.mixin.client;

import com.fae_feather.witchs_feast.util.HerbUtil;
import net.minecraft.advancement.Advancement;
import net.minecraft.client.gui.screen.advancement.AdvancementTab;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AdvancementTab.class)
public abstract class AdvancementTabMixin {
  @Inject(method = "addAdvancement", at = @At("HEAD"), cancellable = true)
  private void witchs_feast$hideBookUnlocks(Advancement advancement, CallbackInfo ci) {
    if (HerbUtil.isBookUnlock(advancement.getId())) ci.cancel();
  }
}
