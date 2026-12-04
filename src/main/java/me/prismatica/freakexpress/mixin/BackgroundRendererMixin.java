package me.prismatica.freakexpress.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import me.prismatica.freakexpress.effect.ModEffects;
import net.minecraft.client.render.BackgroundRenderer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.awt.*;

@Mixin(BackgroundRenderer.class)
public class BackgroundRendererMixin {

    @Inject(method = "render",at=@At("TAIL"), cancellable = true)
    private static void applyFog(Camera camera, float tickDelta, ClientWorld world, int viewDistance, float skyDarkness, CallbackInfo ci){
        Entity entity = camera.getFocusedEntity();
          if (entity instanceof LivingEntity player && player.hasStatusEffect(StatusEffects.BLINDNESS)) {

            Color color = new Color(0x000000, true);
            RenderSystem.clearColor(color.getRed(), color.getGreen(), color.getBlue(), 0.0F);

        }
    }

}
