package net.krabby7.gearedup.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS;
    public static final Supplier<CreativeModeTab> GEAREDUP_TAB;

    public ModCreativeModeTabs() {
    }

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }

    static {
        CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, "gearedup");
        GEAREDUP_TAB = CREATIVE_MODE_TABS.register("gearedup_tab", () -> CreativeModeTab.builder().title(Component.translatable("itemGroup.gearedup.gearedup_tab")).icon(() -> new ItemStack((ItemLike) ModItems.IRON_HAMMER)).displayItems((pParameters, pOutput) -> {
            pOutput.accept(ModItems.WOODEN_HAMMER);
            pOutput.accept(ModItems.STONE_HAMMER);
            pOutput.accept(ModItems.IRON_HAMMER);
            pOutput.accept(ModItems.GOLDEN_HAMMER);
            pOutput.accept(ModItems.DIAMOND_HAMMER);
            pOutput.accept(ModItems.NETHERITE_HAMMER);

            pOutput.accept(ModItems.WOODEN_SCYTHE);
            pOutput.accept(ModItems.STONE_SCYTHE);
            pOutput.accept(ModItems.IRON_SCYTHE);
            pOutput.accept(ModItems.GOLDEN_SCYTHE);
            pOutput.accept(ModItems.DIAMOND_SCYTHE);
            pOutput.accept(ModItems.NETHERITE_SCYTHE);

            pOutput.accept(ModItems.WOODEN_MATTOCK);
            pOutput.accept(ModItems.STONE_MATTOCK);
            pOutput.accept(ModItems.IRON_MATTOCK);
            pOutput.accept(ModItems.GOLDEN_MATTOCK);
            pOutput.accept(ModItems.DIAMOND_MATTOCK);
            pOutput.accept(ModItems.NETHERITE_MATTOCK);

        }).build());
    }
}
