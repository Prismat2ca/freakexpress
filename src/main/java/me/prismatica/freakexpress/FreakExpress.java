package me.prismatica.freakexpress;

import me.prismatica.freakexpress.block.ModBlocks;
import me.prismatica.freakexpress.block.entity.ModBlockEntities;
import me.prismatica.freakexpress.component.ModDataComponentTypes;
import me.prismatica.freakexpress.config.ModConfig;
import me.prismatica.freakexpress.effect.ModEffects;
import me.prismatica.freakexpress.item.ModItems;
import me.prismatica.freakexpress.packet.ChannelC2SPacket;
import me.prismatica.freakexpress.sound.ModSounds;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FreakExpress implements ModInitializer {
    public static final String MOD_ID = "freakexpress";

    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        ModConfig.read();


        PayloadTypeRegistry.playC2S().register(
                ChannelC2SPacket.ID,
                ChannelC2SPacket.CODEC

        );

        ServerPlayNetworking.registerGlobalReceiver(
                ChannelC2SPacket.ID,
                ((payload, context) -> context.server().execute(() ->{

                })));

        ModItems.registerModItems();
        ModSounds.registerSounds();
        ModBlocks.registerModBlocks();
        ModEffects.registerEffects();
        ModBlockEntities.registerBLockEntities();
        ModDataComponentTypes.registerDataComponentTypes();





    }



}