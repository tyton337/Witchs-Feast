package com.fae_feather.witchs_feast.effect;

import net.minecraft.entity.LivingEntity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.ServerTask;

public final class EffectRemoval {
  private static final ThreadLocal<Boolean> REAPPLYING = ThreadLocal.withInitial(() -> false);

  private EffectRemoval() {
  }

  public static boolean isReapplying() {
    return REAPPLYING.get();
  }

  public static void whileReapplying(Runnable action) {
    boolean previous = REAPPLYING.get();
    REAPPLYING.set(true);
    try {
      action.run();
    } finally {
      REAPPLYING.set(previous);
    }
  }

  public static void afterRemoval(LivingEntity entity, Runnable action) {
    MinecraftServer server = entity.getServer();
    if (server == null) return;
    server.send(new ServerTask(server.getTicks(), () -> {
      if (!entity.isRemoved()) action.run();
    }));
  }
}
