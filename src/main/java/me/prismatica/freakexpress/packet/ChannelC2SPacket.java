package me.prismatica.freakexpress.packet;



import me.prismatica.freakexpress.FreakExpress;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record ChannelC2SPacket(int temp) implements CustomPayload {
    public static final Identifier CHANNEL_ID = Identifier.of(FreakExpress.MOD_ID, "channel");
    public static final Id<ChannelC2SPacket> ID = new Id<>(CHANNEL_ID);

    public static final PacketCodec<RegistryByteBuf, ChannelC2SPacket> CODEC = PacketCodec.tuple(

            PacketCodecs.INTEGER, ChannelC2SPacket::temp,
            ChannelC2SPacket::new
    );

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }

}