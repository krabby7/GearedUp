package net.krabby7.gearedup.event;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.krabby7.gearedup.GearedUp;
import net.krabby7.gearedup.enchantment.ModEnchantments;
import net.krabby7.gearedup.item.ModItems;
import net.krabby7.gearedup.item.custom.HammerItem;
import net.krabby7.gearedup.item.custom.ScytheItem;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.EnchantedBookItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.village.VillagerTradesEvent;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@EventBusSubscriber
public class ModEvents {
    // Done with the help of https://github.com/CoFH/CoFHCore/blob/1.19.x/src/main/java/cofh/core/event/AreaEffectEvents.java
    // Don't be a jerk License
    private static final Set<BlockPos> HARVESTED_BLOCKS = new HashSet<>();
    @SubscribeEvent
    public static void onHammerUsage(BlockEvent.BreakEvent event) {
        Player player = event.getPlayer();
        ItemStack mainHandItem = player.getMainHandItem();
        int range = 1;

        if(mainHandItem.getItem() instanceof HammerItem hammer && player instanceof ServerPlayer serverPlayer) {
            BlockPos initialBlockPos = event.getPos();
            if(HARVESTED_BLOCKS.contains(initialBlockPos)) {
                return;
            }

            ItemEnchantments itemEnchantments = mainHandItem.get(DataComponents.ENCHANTMENTS);
            assert itemEnchantments != null;
            range += itemEnchantments.getLevel(player.registryAccess().holderOrThrow(ModEnchantments.DEMOLISHING));


            for(BlockPos pos : HammerItem.getBlocksToBeDestroyed(range, initialBlockPos, serverPlayer)) {
                //Checks for if the hammer is the correct tool for the block
                boolean correctToolDrops = hammer.isCorrectToolForDrops(mainHandItem, event.getLevel().getBlockState(pos));

                //Pulverizing enchantment stuff here, converts certain blocks to other blocks and overwrites correctToolDrops
                if (itemEnchantments.getLevel(player.registryAccess().holderOrThrow(ModEnchantments.PULVERIZING)) >= 1){
                    //stone -> gravel
                    if(serverPlayer.level().getBlockState(pos).equals(Blocks.STONE.defaultBlockState()) || serverPlayer.level().getBlockState(pos).equals(Blocks.COBBLESTONE.defaultBlockState()) || serverPlayer.level().getBlockState(pos).equals(Blocks.MOSSY_COBBLESTONE.defaultBlockState())){
                        correctToolDrops = true;
                        serverPlayer.level().setBlock(pos, Blocks.GRAVEL.defaultBlockState(), 0);
                    }
                    //gravel -> dirt
                    else if(serverPlayer.level().getBlockState(pos).equals(Blocks.GRAVEL.defaultBlockState())){
                        correctToolDrops = true;
                        serverPlayer.level().setBlock(pos, Blocks.DIRT.defaultBlockState(), 0);
                    }
                    //dirt & grass blocks -> sand
                    else if(serverPlayer.level().getBlockState(pos).equals(Blocks.DIRT.defaultBlockState()) || serverPlayer.level().getBlockState(pos).equals(Blocks.COARSE_DIRT.defaultBlockState()) || serverPlayer.level().getBlockState(pos).equals(Blocks.ROOTED_DIRT.defaultBlockState()) || serverPlayer.level().getBlockState(pos).equals(Blocks.GRASS_BLOCK.defaultBlockState())){
                        correctToolDrops = true;
                        serverPlayer.level().setBlock(pos, Blocks.SAND.defaultBlockState(), 0);
                    }
                    //sandstone -> sand
                    else if(serverPlayer.level().getBlockState(pos).equals(Blocks.SANDSTONE.defaultBlockState())){
                        correctToolDrops = true;
                        serverPlayer.level().setBlock(pos, Blocks.SAND.defaultBlockState(), 0);
                    }
                    //red sandstone -> red sand
                    else if(serverPlayer.level().getBlockState(pos).equals(Blocks.RED_SANDSTONE.defaultBlockState())){
                        correctToolDrops = true;
                        serverPlayer.level().setBlock(pos, Blocks.RED_SAND.defaultBlockState(), 0);
                    }
                    //soul soil -> soul sand
                    else if(serverPlayer.level().getBlockState(pos).equals(Blocks.SOUL_SOIL.defaultBlockState())){
                        correctToolDrops = true;
                        serverPlayer.level().setBlock(pos, Blocks.SOUL_SAND.defaultBlockState(), 0);
                    }
                    //white concrete -> white concrete powder
                    else if(serverPlayer.level().getBlockState(pos).equals(Blocks.WHITE_CONCRETE.defaultBlockState())){
                        correctToolDrops = true;
                        serverPlayer.level().setBlock(pos, Blocks.WHITE_CONCRETE_POWDER.defaultBlockState(), 0);
                    }
                    //light gray concrete -> light gray concrete powder
                    else if(serverPlayer.level().getBlockState(pos).equals(Blocks.LIGHT_GRAY_CONCRETE.defaultBlockState())){
                        correctToolDrops = true;
                        serverPlayer.level().setBlock(pos, Blocks.LIGHT_GRAY_CONCRETE_POWDER.defaultBlockState(), 0);
                    }
                    //gray concrete -> gray concrete powder
                    else if(serverPlayer.level().getBlockState(pos).equals(Blocks.GRAY_CONCRETE.defaultBlockState())){
                        correctToolDrops = true;
                        serverPlayer.level().setBlock(pos, Blocks.GRAY_CONCRETE_POWDER.defaultBlockState(), 0);
                    }
                    //black concrete -> black concrete powder
                    else if(serverPlayer.level().getBlockState(pos).equals(Blocks.BLACK_CONCRETE.defaultBlockState())){
                        correctToolDrops = true;
                        serverPlayer.level().setBlock(pos, Blocks.BLACK_CONCRETE_POWDER.defaultBlockState(), 0);
                    }
                    //red concrete -> red concrete powder
                    else if(serverPlayer.level().getBlockState(pos).equals(Blocks.RED_CONCRETE.defaultBlockState())){
                        correctToolDrops = true;
                        serverPlayer.level().setBlock(pos, Blocks.RED_CONCRETE_POWDER.defaultBlockState(), 0);
                    }
                    //orange concrete -> orange concrete powder
                    else if(serverPlayer.level().getBlockState(pos).equals(Blocks.ORANGE_CONCRETE.defaultBlockState())){
                        correctToolDrops = true;
                        serverPlayer.level().setBlock(pos, Blocks.ORANGE_CONCRETE_POWDER.defaultBlockState(), 0);
                    }
                    //yellow concrete -> yellow concrete powder
                    else if(serverPlayer.level().getBlockState(pos).equals(Blocks.YELLOW_CONCRETE.defaultBlockState())){
                        correctToolDrops = true;
                        serverPlayer.level().setBlock(pos, Blocks.YELLOW_CONCRETE_POWDER.defaultBlockState(), 0);
                    }
                    //lime concrete -> lime concrete powder
                    else if(serverPlayer.level().getBlockState(pos).equals(Blocks.LIME_CONCRETE.defaultBlockState())){
                        correctToolDrops = true;
                        serverPlayer.level().setBlock(pos, Blocks.LIME_CONCRETE_POWDER.defaultBlockState(), 0);
                    }
                    //green concrete -> green concrete powder
                    else if(serverPlayer.level().getBlockState(pos).equals(Blocks.GREEN_CONCRETE.defaultBlockState())){
                        correctToolDrops = true;
                        serverPlayer.level().setBlock(pos, Blocks.GREEN_CONCRETE_POWDER.defaultBlockState(), 0);
                    }
                    //light blue concrete -> light blue concrete powder
                    else if(serverPlayer.level().getBlockState(pos).equals(Blocks.LIGHT_BLUE_CONCRETE.defaultBlockState())){
                        correctToolDrops = true;
                        serverPlayer.level().setBlock(pos, Blocks.LIGHT_BLUE_CONCRETE_POWDER.defaultBlockState(), 0);
                    }
                    //cyan concrete -> cyan concrete powder
                    else if(serverPlayer.level().getBlockState(pos).equals(Blocks.CYAN_CONCRETE.defaultBlockState())){
                        correctToolDrops = true;
                        serverPlayer.level().setBlock(pos, Blocks.CYAN_CONCRETE_POWDER.defaultBlockState(), 0);
                    }
                    //blue concrete -> blue concrete powder
                    else if(serverPlayer.level().getBlockState(pos).equals(Blocks.BLUE_CONCRETE.defaultBlockState())){
                        correctToolDrops = true;
                        serverPlayer.level().setBlock(pos, Blocks.BLUE_CONCRETE_POWDER.defaultBlockState(), 0);
                    }
                    //purple concrete -> purple concrete powder
                    else if(serverPlayer.level().getBlockState(pos).equals(Blocks.PURPLE_CONCRETE.defaultBlockState())){
                        correctToolDrops = true;
                        serverPlayer.level().setBlock(pos, Blocks.PURPLE_CONCRETE_POWDER.defaultBlockState(), 0);
                    }
                    //magenta concrete -> magenta concrete powder
                    else if(serverPlayer.level().getBlockState(pos).equals(Blocks.MAGENTA_CONCRETE.defaultBlockState())){
                        correctToolDrops = true;
                        serverPlayer.level().setBlock(pos, Blocks.MAGENTA_CONCRETE_POWDER.defaultBlockState(), 0);
                    }
                    //pink concrete -> pink concrete powder
                    else if(serverPlayer.level().getBlockState(pos).equals(Blocks.PINK_CONCRETE.defaultBlockState())){
                        correctToolDrops = true;
                        serverPlayer.level().setBlock(pos, Blocks.PINK_CONCRETE_POWDER.defaultBlockState(), 0);
                    }
                    //brown concrete -> brown concrete powder
                    else if(serverPlayer.level().getBlockState(pos).equals(Blocks.BROWN_CONCRETE.defaultBlockState())){
                        correctToolDrops = true;
                        serverPlayer.level().setBlock(pos, Blocks.BROWN_CONCRETE_POWDER.defaultBlockState(), 0);
                    }
                }

                if(pos == initialBlockPos || !correctToolDrops) {
                    continue;
                }

                HARVESTED_BLOCKS.add(pos);
                serverPlayer.gameMode.destroyBlock(pos);
                HARVESTED_BLOCKS.remove(pos);
            }
        }
    }

    @SubscribeEvent
    public static void onScytheUsage(BlockEvent.BreakEvent event) {
        Player player = event.getPlayer();
        ItemStack mainHandItem = player.getMainHandItem();
        int range = 1;

        if(mainHandItem.getItem() instanceof ScytheItem scythe && player instanceof ServerPlayer serverPlayer) {
            BlockPos initialBlockPos = event.getPos();
            if(HARVESTED_BLOCKS.contains(initialBlockPos)) {
                return;
            }

            ItemEnchantments itemEnchantments = mainHandItem.get(DataComponents.ENCHANTMENTS);
            assert itemEnchantments != null;
            range += itemEnchantments.getLevel(player.registryAccess().holderOrThrow(ModEnchantments.DEMOLISHING));

            for(BlockPos pos : ScytheItem.getBlocksToBeDestroyed(range, initialBlockPos, serverPlayer)) {
                if(pos == initialBlockPos || !scythe.isCorrectToolForDrops(mainHandItem, event.getLevel().getBlockState(pos))) {
                    continue;
                }

                HARVESTED_BLOCKS.add(pos);
                serverPlayer.gameMode.destroyBlock(pos);
                HARVESTED_BLOCKS.remove(pos);
            }
        }
    }

    @SubscribeEvent
    public static void addCustomTrades(VillagerTradesEvent event) {
        if(event.getType() == VillagerProfession.TOOLSMITH) {
            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();

            trades.get(1).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemCost(Items.EMERALD, 1),
                    new ItemStack(ModItems.STONE_HAMMER.get(), 1), 12, 1, 0.2f
            ));

            trades.get(1).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemCost(Items.EMERALD, 1),
                    new ItemStack(ModItems.STONE_MATTOCK.get(), 1), 12, 1, 0.2f
            ));

            trades.get(1).add((pTrader, pRandom) -> new MerchantOffer(
                    new ItemCost(Items.EMERALD, 1),
                    new ItemStack(ModItems.STONE_SCYTHE.get(), 1), 12, 1, 0.2f
            ));

            trades.get(3).add((pTrader, pRandom) -> new VillagerTrades.EnchantedItemForEmeralds(ModItems.IRON_MATTOCK.get(), 3, 3, 10, 0.2f).getOffer(pTrader, pRandom));

            trades.get(3).add((pTrader, pRandom) -> new VillagerTrades.EnchantedItemForEmeralds(ModItems.IRON_HAMMER.get(), 4, 3, 10, 0.2f).getOffer(pTrader, pRandom));

            trades.get(3).add((pTrader, pRandom) -> new VillagerTrades.EnchantedItemForEmeralds(ModItems.IRON_SCYTHE.get(), 3, 3, 10, 0.2f).getOffer(pTrader, pRandom));

            trades.get(4).add((pTrader, pRandom) -> new VillagerTrades.EnchantedItemForEmeralds(ModItems.DIAMOND_MATTOCK.get(), 12, 3, 15, 0.2f).getOffer(pTrader, pRandom));

            trades.get(4).add((pTrader, pRandom) -> new VillagerTrades.EnchantedItemForEmeralds(ModItems.DIAMOND_SCYTHE.get(), 13, 3, 15, 0.2f).getOffer(pTrader, pRandom));

            trades.get(5).add((pTrader, pRandom) -> new VillagerTrades.EnchantedItemForEmeralds(ModItems.DIAMOND_HAMMER.get(), 15, 3, 30, 0.2f).getOffer(pTrader, pRandom));
        }
    }
}