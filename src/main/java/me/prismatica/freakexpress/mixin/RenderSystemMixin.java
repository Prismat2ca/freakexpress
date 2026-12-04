package me.prismatica.freakexpress.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import me.prismatica.freakexpress.effect.ModEffects;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.awt.*;

import static com.mojang.blaze3d.systems.RenderSystem.assertOnRenderThread;

@Mixin(RenderSystem.class)
public class RenderSystemMixin {
    @Shadow
    private static float shaderFogEnd;
    @Inject(method = "setShaderFogEnd",at = @At("HEAD"),cancellable = true)
    private static void setShaderFogEnd(float end, CallbackInfo ci) {
        PlayerEntity player = MinecraftClient.getInstance().player;
        if(player!=null && player.hasStatusEffect(StatusEffects.BLINDNESS)){
            assertOnRenderThread();
            shaderFogEnd=2f;
            Color color = new Color(0x000000, true);
            //this one makes terrain black
            RenderSystem.setShaderFogColor(color.getRed(), color.getGreen(), color.getBlue(), 1F);
            //this changes the lower band black
            //RenderSystem.clearColor(color.getRed(), color.getGreen(), color.getBlue(), 0.5F);
            ci.cancel();
        }
    }
}
