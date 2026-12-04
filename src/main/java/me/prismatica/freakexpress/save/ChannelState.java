package me.prismatica.freakexpress.save;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.PersistentState;
import net.minecraft.world.World;

public class ChannelState extends PersistentState {

    // Your data fields
    public int nextChannel = 100;

    // Empty constructor — used when creating fresh state
    public ChannelState() {}

    @Override
    public NbtCompound writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        nbt.putInt("nextChannel", nextChannel);
        return nbt;
    }

    // Deserialize from NBT (called when loading from disk)
    public static ChannelState fromNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        ChannelState state = new ChannelState();
        state.nextChannel = nbt.getInt("nextChannel");
        return state;
    }
    public static final Type<ChannelState> TYPE = new Type<>(
            ChannelState::new,     // factory: creates fresh instance
            ChannelState::fromNbt, // deserializer: loads from NBT
            null                         // DataFixer: null = not needed
    );

    public static ChannelState getServerState(MinecraftServer server) {
        ServerWorld overworld = server.getWorld(World.OVERWORLD);

        // getOrCreate: loads from disk if it exists, otherwise calls the factory
        ChannelState state = overworld.getPersistentStateManager()
                .getOrCreate(TYPE, "freakexpress");

        // Mark dirty immediately to ensure it's always saved on shutdown
        // (optional — only needed if you want a guaranteed first-save)
        state.markDirty();

        return state;
    }


}