package me.prismatica.freakexpress.effect;

import me.prismatica.freakexpress.FreakExpress;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public class ModEffects {
    public static void registerEffects(){

    }
    public static final RegistryEntry<StatusEffect> BLIND = registerStatusEffect("blind",
            new BlindEffect(StatusEffectCategory.HARMFUL, 0x36ebab));
    public static final RegistryEntry<StatusEffect> MUTE = registerStatusEffect("mute",
            new BlindEffect(StatusEffectCategory.HARMFUL, 0x36ebab));


    private static RegistryEntry<StatusEffect> registerStatusEffect(String name, StatusEffect statusEffect) {
        return Registry.registerReference(Registries.STATUS_EFFECT, Identifier.of(FreakExpress.MOD_ID, name), statusEffect);
    }
}
