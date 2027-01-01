package net.krabby7.gearedup.util;
import net.krabby7.gearedup.GearedUp;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.block.Block;

public class ModTags {

    public static class Items {
        public static final TagKey<Item> MULTIBLOCK_TOOLS = createTag("multiblock_tools");
        public static final TagKey<Item> HAMMERS = createTag("hammers");
        public static final TagKey<Item> SCYTHES = createTag("scythes");

        private static TagKey<Item> createTag(String name) {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(GearedUp.MOD_ID, name));
        }
    }

    public static class Enchantments {
        public static final TagKey<Enchantment> MULTIBLOCK_TOOL_EXCLUSIVE = createTag("multiblock_tool_exclusive");

        private static TagKey<Enchantment> createTag(String name) {
            return TagKey.create(Registries.ENCHANTMENT, ResourceLocation.fromNamespaceAndPath(GearedUp.MOD_ID, name));
            //return ModTags.Enchantments.create(String.valueOf(ResourceLocation.fromNamespaceAndPath(GearedUp.MOD_ID, name)));
        }

//        private static TagKey<Enchantment> create(String name) {
//            return TagKey.create(Registries.ENCHANTMENT, ResourceLocation.fromNamespaceAndPath(GearedUp.MOD_ID, name));
//        }
    }
}