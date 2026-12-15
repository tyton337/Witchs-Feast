package com.fae_feather.witchs_feast.mixin.custom;

import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(LivingEntity.class)
public interface LivingEntityInvoker {
  @Invoker("jump")
  void invokeJump();
}