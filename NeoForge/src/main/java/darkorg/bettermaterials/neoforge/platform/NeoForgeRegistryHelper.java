package darkorg.bettermaterials.neoforge.platform;

import darkorg.bettermaterials.common.BetterMaterials;
import darkorg.bettermaterials.common.platform.services.IRegistryHelper;
import darkorg.bettermaterials.common.registry.BetterMaterialsRegistries;
import darkorg.bettermaterials.neoforge.BetterMaterialsNeoForge;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public final class NeoForgeRegistryHelper implements IRegistryHelper {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, BetterMaterials.MOD_ID);
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, BetterMaterials.MOD_ID);
    public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS = DeferredRegister.create(Registries.ARMOR_MATERIAL, BetterMaterials.MOD_ID);

    @Override
    public void initRegistries() {
        BetterMaterialsRegistries.init();

        ARMOR_MATERIALS.register(BetterMaterialsNeoForge.MOD_EVENT_BUS);
        BLOCKS.register(BetterMaterialsNeoForge.MOD_EVENT_BUS);
        ITEMS.register(BetterMaterialsNeoForge.MOD_EVENT_BUS);
    }

    @Override
    public <T extends Item> Supplier<T> registerItem(ResourceLocation pResourceLocation, Supplier<T> pItem) {
        return ITEMS.register(pResourceLocation.getPath(), pItem);
    }

    @Override
    public <T extends Block> Supplier<T> registerBlock(ResourceLocation pResourceLocation, Supplier<T> pBlock) {
        return BLOCKS.register(pResourceLocation.getPath(), pBlock);
    }

    @Override
    public <T extends Block> Supplier<T> registerBlockWithBlockItem(ResourceLocation pResourceLocation, Supplier<T> pBlock) {
        return this.registerBlockWithBlockItem(pResourceLocation, pBlock, new Item.Properties());
    }

    @Override
    public <T extends Block> Supplier<T> registerBlockWithBlockItem(ResourceLocation pResourceLocation, Supplier<T> pBlock, Item.Properties pProperties) {
        Supplier<T> toReturn = this.registerBlock(pResourceLocation, pBlock);

        this.registerItem(pResourceLocation, () -> new BlockItem(toReturn.get(), pProperties));

        return toReturn;
    }

    @Override
    public Holder<ArmorMaterial> registerArmorMaterial(ResourceLocation pResourceLocation, Supplier<ArmorMaterial> pArmorMaterial) {
        return ARMOR_MATERIALS.register(pResourceLocation.getPath(), pArmorMaterial);
    }
}
