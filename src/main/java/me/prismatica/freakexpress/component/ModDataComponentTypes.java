package me.prismatica.freakexpress.component;


import me.prismatica.freakexpress.FreakExpress;
import net.minecraft.component.ComponentType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.util.function.UnaryOperator;

public class ModDataComponentTypes {
//    public static final ComponentType<Integer> CHANNEL =
//            register("channel", builder -> builder.codec(Codec.INT));
//    public static final ComponentType<Boolean> ON =
//            register("on", builder -> builder.codec(Codec.BOOL));
//

    private static <T>ComponentType<T> register(String name, UnaryOperator<ComponentType.Builder<T>> builderOperator){
        return Registry.register(Registries.DATA_COMPONENT_TYPE, Identifier.of(FreakExpress.MOD_ID, name),
                builderOperator.apply(ComponentType.builder()).build());
    }

    public static void registerDataComponentTypes(){

    }
}
