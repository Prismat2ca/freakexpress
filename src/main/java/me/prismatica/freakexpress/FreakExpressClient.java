package me.prismatica.freakexpress;

import me.prismatica.freakexpress.packet.ChannelS2CPacket;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;


public class FreakExpressClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        PayloadTypeRegistry.playS2C().register(
                ChannelS2CPacket.ID,
                ChannelS2CPacket.CODEC
        );






    }
}
