package me.prismatica.freakexpress.mixin;

import dev.doctor4t.wathe.Wathe;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Wathe.class)
public class WatheMixin {
	@Inject(at = @At("HEAD"), method = "isSupporter", cancellable = true)
    private static void isSupporter(PlayerEntity player, CallbackInfoReturnable<Boolean> cir) {
		cir.setReturnValue(true);
	}

}