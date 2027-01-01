package net.krabby7.gearedup.enchantment.custom;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.enchantment.effects.EnchantmentValueEffect;

public record PulverizingEnchantmentEffect(int level) implements EnchantmentValueEffect {
    public static final MapCodec<PulverizingEnchantmentEffect> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(Codec.INT.fieldOf("level").forGetter(PulverizingEnchantmentEffect::level))
                    .apply(instance, PulverizingEnchantmentEffect::new));

//    @Override
//    public void apply(ServerLevel pLevel, int pEnchantmentLevel, EnchantedItemInUse pItem, Entity pEntity, Vec3 pOrigin) {
//        if(pEnchantmentLevel == 1) {
//            EntityType.LIGHTNING_BOLT.spawn(pLevel, pEntity.getOnPos(), MobSpawnType.TRIGGERED);
//        }
//
//        if(pEnchantmentLevel == 2) {
//            EntityType.LIGHTNING_BOLT.spawn(pLevel, pEntity.getOnPos(), MobSpawnType.TRIGGERED);
//            EntityType.LIGHTNING_BOLT.spawn(pLevel, pEntity.getOnPos(), MobSpawnType.TRIGGERED);
//        }
//    }

    @Override
    public float process(int i, RandomSource randomSource, float v) {
        return 0;
    }

    @Override
    public MapCodec<? extends EnchantmentValueEffect> codec() {
        return CODEC;
    }
}