package darkorg.bettermaterials.forge.event;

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
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

@Mod.EventBusSubscriber(modid = BetterMaterials.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class ForgeModClientEvents {
    @SubscribeEvent
    public static void onCreativeModeTabs(BuildCreativeModeTabContentsEvent event) {
        ResourceKey<CreativeModeTab> tabKey = event.getTabKey();

        if (tabKey == CreativeModeTabs.BUILDING_BLOCKS) {
            putBefore(event, Items.COAL_BLOCK, BetterMaterialsBlocks.CHARCOAL_BLOCK.get());
            putBefore(event, BetterMaterialsBlocks.CHARCOAL_BLOCK.get(), BetterMaterialsBlocks.FLINT_BLOCK.get());
        }

        if (tabKey == CreativeModeTabs.COMBAT) {
            putBefore(event, Items.STONE_SWORD, BetterMaterialsItems.BONE_SWORD.get());
            putBefore(event, Items.STONE_SWORD, BetterMaterialsItems.FLINT_SWORD.get());
            putBefore(event, Items.IRON_SWORD, BetterMaterialsItems.COPPER_SWORD.get());
            putBefore(event, Items.DIAMOND_SWORD, BetterMaterialsItems.EMERALD_SWORD.get());
            putBefore(event, Items.DIAMOND_SWORD, BetterMaterialsItems.AMETHYST_SWORD.get());

            putBefore(event, Items.STONE_AXE, BetterMaterialsItems.BONE_AXE.get());
            putBefore(event, Items.STONE_AXE, BetterMaterialsItems.FLINT_AXE.get());
            putBefore(event, Items.IRON_AXE, BetterMaterialsItems.COPPER_AXE.get());
            putBefore(event, Items.DIAMOND_AXE, BetterMaterialsItems.EMERALD_AXE.get());
            putBefore(event, Items.DIAMOND_AXE, BetterMaterialsItems.AMETHYST_AXE.get());

            for (Supplier<Item> item : ModReference.COPPER_ARMOR) {
                putBefore(event, Items.IRON_HELMET, item.get());
            }

            for (List<Supplier<Item>> armorSet : Arrays.asList(ModReference.EMERALD_ARMOR, ModReference.AMETHYST_ARMOR)) {
                for (Supplier<Item> item : armorSet) {
                    putBefore(event, Items.DIAMOND_HELMET, item.get());
                }
            }

            putBefore(event, Items.IRON_HORSE_ARMOR, BetterMaterialsItems.COPPER_HORSE_ARMOR.get());
            putBefore(event, Items.DIAMOND_HORSE_ARMOR, BetterMaterialsItems.EMERALD_HORSE_ARMOR.get());
            putBefore(event, Items.DIAMOND_HORSE_ARMOR, BetterMaterialsItems.AMETHYST_HORSE_ARMOR.get());
        }

        if (tabKey == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            for (Supplier<Item> item : ModReference.BONE_TOOLS) {
                putBefore(event, Items.STONE_SHOVEL, item.get());
            }

            for (Supplier<Item> item : ModReference.FLINT_TOOLS) {
                putBefore(event, Items.STONE_SHOVEL, item.get());
            }

            for (Supplier<Item> item : ModReference.COPPER_TOOLS) {
                putBefore(event, Items.IRON_SHOVEL, item.get());
            }

            for (List<Supplier<Item>> toolSet : Arrays.asList(ModReference.EMERALD_TOOLS, ModReference.AMETHYST_TOOLS)) {
                for (Supplier<Item> item : toolSet) {
                    putBefore(event, Items.DIAMOND_SHOVEL, item.get());
                }
            }

            putBefore(event, Items.SHEARS, BetterMaterialsItems.COPPER_SHEARS.get());
        }
    }

    private static void putBefore(BuildCreativeModeTabContentsEvent event, ItemLike before, ItemLike item) {
        event.getEntries().putBefore(new ItemStack(before), new ItemStack(item), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
    }
}
