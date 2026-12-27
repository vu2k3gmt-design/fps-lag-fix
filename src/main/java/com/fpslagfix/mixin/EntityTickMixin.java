package com.fpslagfix.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class EntityTickMixin {
    private int tickCounter = 0;

    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void onTick(CallbackInfo ci) {
        Entity entity = (Entity)(Object)this;
        World world = entity.getWorld();
        
        if (world.isClient) {
            double dist = entity.squaredDistanceTo(entity.getWorld().getPlayerByUuid(entity.getWorld().getPlayers().get(0).getUuid()));
            int tickInterval = dist > 96 * 96 ? 4 : (dist > 48 * 48 ? 2 : 1);
            
            if (tickInterval > 1 && ++tickCounter % tickInterval != 0) {
                ci.cancel();
            }
        }
    }
}

