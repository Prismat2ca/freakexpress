package me.prismatica.freakexpress.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import me.prismatica.freakexpress.effect.ModEffects;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ClientWorld.class)
public class ClientWorldMixin {
    @ModifyReturnValue(method = "getSkyBrightness", at = @At("RETURN"))
    public float getSkyColor(float original) {
        PlayerEntity player = MinecraftClient.getInstance().player;
        if(player!=null && player.hasStatusEffect(ModEffects.BLIND)){
            return 0;
        }
        return original;
    }
}
