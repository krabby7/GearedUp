package net.krabby7.gearedup.item;

import net.krabby7.gearedup.GearedUp;
import net.krabby7.gearedup.item.custom.HammerItem;
import net.krabby7.gearedup.item.custom.MattockItem;
import net.krabby7.gearedup.item.custom.ScytheItem;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(GearedUp.MOD_ID);


    public static final DeferredItem<Item> WOODEN_HAMMER = ITEMS.register("wooden_hammer",
            () -> new HammerItem(Tiers.WOOD,
                    new Item.Properties().attributes(PickaxeItem.createAttributes(Tiers.WOOD, 8, -3.3f))));

    public static final DeferredItem<Item> STONE_HAMMER = ITEMS.register("stone_hammer",
            () -> new HammerItem(Tiers.STONE,
                    new Item.Properties().attributes(PickaxeItem.createAttributes(Tiers.STONE, 8, -3.3f))));

    public static final DeferredItem<Item> IRON_HAMMER = ITEMS.register("iron_hammer",
            () -> new HammerItem(Tiers.IRON,
                    new Item.Properties().attributes(PickaxeItem.createAttributes(Tiers.IRON, 8, -3.3f))));

    public static final DeferredItem<Item> GOLDEN_HAMMER = ITEMS.register("golden_hammer",
            () -> new HammerItem(Tiers.GOLD,
                    new Item.Properties().attributes(PickaxeItem.createAttributes(Tiers.GOLD, 8, -3.3f))));

    public static final DeferredItem<Item> DIAMOND_HAMMER = ITEMS.register("diamond_hammer",
            () -> new HammerItem(Tiers.DIAMOND,
                    new Item.Properties().attributes(PickaxeItem.createAttributes(Tiers.DIAMOND, 8, -3.3f))));

    public static final DeferredItem<Item> NETHERITE_HAMMER = ITEMS.register("netherite_hammer",
            () -> new HammerItem(Tiers.NETHERITE,
                    new Item.Properties().attributes(PickaxeItem.createAttributes(Tiers.NETHERITE, 8, -3.3f))
                            ));


    public static final DeferredItem<Item> WOODEN_SCYTHE = ITEMS.register("wooden_scythe",
            () -> new ScytheItem(Tiers.WOOD,
                    new Item.Properties().attributes(ScytheItem.createAttributes(Tiers.WOOD, 5, -2.8f))));

    public static final DeferredItem<Item> STONE_SCYTHE = ITEMS.register("stone_scythe",
            () -> new ScytheItem(Tiers.STONE,
                    new Item.Properties().attributes(ScytheItem.createAttributes(Tiers.STONE, 5, -2.8f))));

    public static final DeferredItem<Item> IRON_SCYTHE = ITEMS.register("iron_scythe",
            () -> new ScytheItem(Tiers.IRON,
                    new Item.Properties().attributes(ScytheItem.createAttributes(Tiers.IRON, 5, -2.8f))));

    public static final DeferredItem<Item> GOLDEN_SCYTHE = ITEMS.register("golden_scythe",
            () -> new ScytheItem(Tiers.GOLD,
                    new Item.Properties().attributes(ScytheItem.createAttributes(Tiers.GOLD, 5, -2.8f))));

    public static final DeferredItem<Item> DIAMOND_SCYTHE = ITEMS.register("diamond_scythe",
            () -> new ScytheItem(Tiers.DIAMOND,
                    new Item.Properties().attributes(ScytheItem.createAttributes(Tiers.DIAMOND, 5, -2.8f))));

    public static final DeferredItem<Item> NETHERITE_SCYTHE = ITEMS.register("netherite_scythe",
            () -> new ScytheItem(Tiers.NETHERITE,
                    new Item.Properties().attributes(ScytheItem.createAttributes(Tiers.NETHERITE, 5, -2.8f))));



    public static final DeferredItem<Item> WOODEN_MATTOCK = ITEMS.register("wooden_mattock",
            () -> new MattockItem(Tiers.WOOD,
                    new Item.Properties().attributes(MattockItem.createAttributes(Tiers.WOOD, 4, -2.8f))
            ));


    public static final DeferredItem<Item> STONE_MATTOCK = ITEMS.register("stone_mattock",
            () -> new MattockItem(Tiers.STONE,
                    new Item.Properties().attributes(MattockItem.createAttributes(Tiers.STONE, 4, -2.8f))
            ));

    public static final DeferredItem<Item> IRON_MATTOCK = ITEMS.register("iron_mattock",
            () -> new MattockItem(Tiers.IRON,
                    new Item.Properties().attributes(MattockItem.createAttributes(Tiers.IRON, 4, -2.8f))
            ));


    public static final DeferredItem<Item> GOLDEN_MATTOCK = ITEMS.register("golden_mattock",
            () -> new MattockItem(Tiers.GOLD,
                    new Item.Properties().attributes(MattockItem.createAttributes(Tiers.GOLD, 4, -2.8f))
            ));


    public static final DeferredItem<Item> DIAMOND_MATTOCK = ITEMS.register("diamond_mattock",
            () -> new MattockItem(Tiers.DIAMOND,
                    new Item.Properties().attributes(MattockItem.createAttributes(Tiers.DIAMOND, 4, -2.8f))
            ));


    public static final DeferredItem<Item> NETHERITE_MATTOCK = ITEMS.register("netherite_mattock",
            () -> new MattockItem(Tiers.NETHERITE,
                    new Item.Properties().attributes(MattockItem.createAttributes(Tiers.NETHERITE, 4, -2.8f))
            ));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}