package net.krabby7.gearedup.enchantment;

import com.mojang.serialization.MapCodec;
import net.krabby7.gearedup.GearedUp;
import net.krabby7.gearedup.enchantment.custom.DemolishingEnchantmentEffect;
import net.krabby7.gearedup.enchantment.custom.PulverizingEnchantmentEffect;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.effects.EnchantmentAttributeEffect;
import net.minecraft.world.item.enchantment.effects.EnchantmentEntityEffect;
import net.minecraft.world.item.enchantment.effects.EnchantmentValueEffect;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEnchantmentEffects {
    public static final DeferredRegister<MapCodec<? extends EnchantmentValueEffect>> VALUE_ENCHANTMENT_EFFECTS =
            DeferredRegister.create(Registries.ENCHANTMENT_VALUE_EFFECT_TYPE, GearedUp.MOD_ID);

    public static final Supplier<MapCodec<? extends EnchantmentValueEffect>> DEMOLISHING =
            registerEnchantmentEffect("demolishing", DemolishingEnchantmentEffect.CODEC);

    public static final Supplier<MapCodec<? extends EnchantmentValueEffect>> PULVERIZING =
            registerEnchantmentEffect("pulverizing", PulverizingEnchantmentEffect.CODEC);


    private static Supplier<MapCodec<? extends EnchantmentValueEffect>> registerEnchantmentEffect(String name,
                                                                                                   MapCodec<? extends EnchantmentValueEffect> codec) {
        return VALUE_ENCHANTMENT_EFFECTS.register(name, () -> codec);
    }

    public static void register(IEventBus eventBus) {
        VALUE_ENCHANTMENT_EFFECTS.register(eventBus);
    }
}