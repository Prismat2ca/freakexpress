package me.prismatica.freakexpress.util;

import me.prismatica.freakexpress.FreakExpress;
import net.minecraft.block.Block;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class ModTags {
    public static class Blocks {



        private static TagKey<Block> createTag(String name){
            return TagKey.of(RegistryKeys.BLOCK, Identifier.of(FreakExpress.MOD_ID, name));
        }
    }
}
