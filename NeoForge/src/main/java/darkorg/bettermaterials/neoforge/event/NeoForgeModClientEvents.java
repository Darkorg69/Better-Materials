package darkorg.bettermaterials.neoforge.event;

import darkorg.bettermaterials.common.BetterMaterials;
import darkorg.bettermaterials.common.registry.BetterMaterialsBlocks;
import darkorg.bettermaterials.common.registry.BetterMaterialsItems;
import darkorg.bettermaterials.common.registry.ModReference;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

@EventBusSubscriber(modid = BetterMaterials.MOD_ID)
public final class NeoForgeModClientEvents {
    @SubscribeEvent
    public static void onCreativeModeTabs(BuildCreativeModeTabContentsEvent event) {
        ResourceKey<CreativeModeTab> tabKey = event.getTabKey();

        if (tabKey == CreativeModeTabs.BUILDING_BLOCKS) {
            insertBefore(event, Items.COAL_BLOCK, BetterMaterialsBlocks.CHARCOAL_BLOCK.get());
            insertBefore(event, BetterMaterialsBlocks.CHARCOAL_BLOCK.get(), BetterMaterialsBlocks.FLINT_BLOCK.get());
        }

        if (tabKey == CreativeModeTabs.COMBAT) {
            insertBefore(event, Items.STONE_SWORD, BetterMaterialsItems.BONE_SWORD.get());
            insertBefore(event, Items.STONE_SWORD, BetterMaterialsItems.FLINT_SWORD.get());
            insertBefore(event, Items.IRON_SWORD, BetterMaterialsItems.COPPER_SWORD.get());
            insertBefore(event, Items.DIAMOND_SWORD, BetterMaterialsItems.EMERALD_SWORD.get());
            insertBefore(event, Items.DIAMOND_SWORD, BetterMaterialsItems.AMETHYST_SWORD.get());

            insertBefore(event, Items.STONE_AXE, BetterMaterialsItems.BONE_AXE.get());
            insertBefore(event, Items.STONE_AXE, BetterMaterialsItems.FLINT_AXE.get());
            insertBefore(event, Items.IRON_AXE, BetterMaterialsItems.COPPER_AXE.get());
            insertBefore(event, Items.DIAMOND_AXE, BetterMaterialsItems.EMERALD_AXE.get());
            insertBefore(event, Items.DIAMOND_AXE, BetterMaterialsItems.AMETHYST_AXE.get());

            for (Supplier<Item> item : ModReference.COPPER_ARMOR) {
                insertBefore(event, Items.IRON_HELMET, item.get());
            }

            for (List<Supplier<Item>> armorSet : Arrays.asList(ModReference.EMERALD_ARMOR, ModReference.AMETHYST_ARMOR)) {
                for (Supplier<Item> item : armorSet) {
                    insertBefore(event, Items.DIAMOND_HELMET, item.get());
                }
            }

            insertBefore(event, Items.IRON_HORSE_ARMOR, BetterMaterialsItems.COPPER_HORSE_ARMOR.get());
            insertBefore(event, Items.DIAMOND_HORSE_ARMOR, BetterMaterialsItems.EMERALD_HORSE_ARMOR.get());
            insertBefore(event, Items.DIAMOND_HORSE_ARMOR, BetterMaterialsItems.AMETHYST_HORSE_ARMOR.get());
        }

        if (tabKey == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            for (Supplier<Item> item : ModReference.BONE_TOOLS) {
                insertBefore(event, Items.STONE_SHOVEL, item.get());
            }

            for (Supplier<Item> item : ModReference.FLINT_TOOLS) {
                insertBefore(event, Items.STONE_SHOVEL, item.get());
            }

            for (Supplier<Item> item : ModReference.COPPER_TOOLS) {
                insertBefore(event, Items.IRON_SHOVEL, item.get());
            }

            for (List<Supplier<Item>> toolSet : Arrays.asList(ModReference.EMERALD_TOOLS, ModReference.AMETHYST_TOOLS)) {
                for (Supplier<Item> item : toolSet) {
                    insertBefore(event, Items.DIAMOND_SHOVEL, item.get());
                }
            }

            insertBefore(event, Items.SHEARS, BetterMaterialsItems.COPPER_SHEARS.get());
        }
    }

    private static void insertBefore(BuildCreativeModeTabContentsEvent event, ItemLike before, ItemLike item) {
        event.insertBefore(new ItemStack(before), new ItemStack(item), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
    }
}
