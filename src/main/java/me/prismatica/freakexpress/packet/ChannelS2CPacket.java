package me.prismatica.freakexpress.packet;



import me.prismatica.freakexpress.FreakExpress;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record ChannelS2CPacket(int channel) implements CustomPayload {
    public static final Identifier CHANNEL_ID = Identifier.of(FreakExpress.MOD_ID, "channel2");
    public static final Id<ChannelS2CPacket> ID = new Id<>(CHANNEL_ID);

    public static final PacketCodec<RegistryByteBuf, ChannelS2CPacket> CODEC = PacketCodec.tuple(

            PacketCodecs.INTEGER, ChannelS2CPacket::channel,
            ChannelS2CPacket::new
    );

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }

}