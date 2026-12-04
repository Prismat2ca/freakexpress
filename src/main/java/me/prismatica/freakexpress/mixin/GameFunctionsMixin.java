package me.prismatica.freakexpress.mixin;

import dev.doctor4t.wathe.Wathe;
import dev.doctor4t.wathe.api.GameMode;
import dev.doctor4t.wathe.api.MapEffect;
import dev.doctor4t.wathe.cca.GameWorldComponent;
import dev.doctor4t.wathe.game.GameFunctions;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameFunctions.class)
public class GameFunctionsMixin {
    @Inject(at = @At("TAIL"), method = "startGame")
    private static void startGame(ServerWorld world, GameMode gameMode, MapEffect mapEffect, int time, CallbackInfo ci) {
        GameWorldComponent game = GameWorldComponent.KEY.get(world);

        game.setGameStatus(GameWorldComponent.GameStatus.STARTING);
        for (ServerPlayerEntity player : world.getPlayers()) {
            player.sendMessage(Text.literal("This Override was brought to you by PRISMATICA GAMING (feels the aura)"), true);


        }
    }
}
