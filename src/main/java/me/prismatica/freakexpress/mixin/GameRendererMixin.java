package me.prismatica.freakexpress.mixin;

import me.prismatica.freakexpress.FreakExpress;
import net.minecraft.client.gl.PostEffectProcessor;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)

public abstract class GameRendererMixin {
    @Shadow
    protected abstract void loadPostProcessor(Identifier id);
    @Shadow
    private boolean postProcessorEnabled;

    @Shadow
    @Nullable
    public abstract PostEffectProcessor getPostProcessor();

    @Inject(method = "render" ,at=@At("HEAD"))
    public void blackandwhite(RenderTickCounter tickCounter, boolean tick, CallbackInfo ci){
        if (this.getPostProcessor()==null ||!this.getPostProcessor().getName().equals(Identifier.of(FreakExpress.MOD_ID, "shaders/post/grayscale.json").toString())) {
            this.loadPostProcessor(Identifier.of(FreakExpress.MOD_ID, "shaders/post/grayscale.json"));
        }
        this.postProcessorEnabled = true;

    }
}
