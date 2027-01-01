package net.krabby7.gearedup.enchantment;

import net.krabby7.gearedup.GearedUp;
import net.krabby7.gearedup.util.ModTags;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.EnchantmentTarget;

public class ModEnchantments {
    public static final ResourceKey<Enchantment> DEMOLISHING = ResourceKey.create(Registries.ENCHANTMENT,
            ResourceLocation.fromNamespaceAndPath(GearedUp.MOD_ID, "demolishing"));

    public static final ResourceKey<Enchantment> PULVERIZING = ResourceKey.create(Registries.ENCHANTMENT,
            ResourceLocation.fromNamespaceAndPath(GearedUp.MOD_ID, "pulverizing"));

    public static void bootstrap(BootstrapContext<Enchantment> context) {
        var enchantment = context.lookup(Registries.ENCHANTMENT);
        var items = context.lookup(Registries.ITEM);

        register(context, DEMOLISHING, Enchantment.enchantment(Enchantment.definition(items.getOrThrow(ModTags.Items.MULTIBLOCK_TOOLS),
                        items.getOrThrow(ModTags.Items.MULTIBLOCK_TOOLS), 2, 1,
                        Enchantment.dynamicCost(15, 8), Enchantment.dynamicCost(65, 8), 3, EquipmentSlotGroup.MAINHAND))
                .exclusiveWith(enchantment.getOrThrow(ModTags.Enchantments.MULTIBLOCK_TOOL_EXCLUSIVE))
                );

        register(context, PULVERIZING, Enchantment.enchantment(Enchantment.definition(items.getOrThrow(ModTags.Items.HAMMERS),
                        items.getOrThrow(ModTags.Items.HAMMERS), 1, 1,
                        Enchantment.dynamicCost(15, 8), Enchantment.dynamicCost(65, 8), 3, EquipmentSlotGroup.MAINHAND))
                .exclusiveWith(enchantment.getOrThrow(EnchantmentTags.MINING_EXCLUSIVE))
        );
    }

    private static void register(BootstrapContext<Enchantment> context, ResourceKey<Enchantment> key, Enchantment.Builder builder) {
        context.register(key, builder.build(key.location()));
    }
}