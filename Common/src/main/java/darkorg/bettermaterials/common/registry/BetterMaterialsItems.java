package darkorg.bettermaterials.common.registry;

import darkorg.bettermaterials.common.BetterMaterials;
import darkorg.bettermaterials.common.platform.Services;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.Tool;

import java.util.function.Supplier;

public abstract class BetterMaterialsItems {
    public static final Supplier<Item> BONE_SWORD = registerSword("bone_sword", BetterMaterialsTiers.BONE, 3, -2.4F);
    public static final Supplier<Item> BONE_SHOVEL = registerShovel("bone_shovel", BetterMaterialsTiers.BONE, 1.5F, -3.0F);
    public static final Supplier<Item> BONE_PICKAXE = registerPickaxe("bone_pickaxe", BetterMaterialsTiers.BONE, 1, -2.8F);
    public static final Supplier<Item> BONE_AXE = registerAxe("bone_axe", BetterMaterialsTiers.BONE, 6.0F, -3.2F);
    public static final Supplier<Item> BONE_HOE = registerHoe("bone_hoe", BetterMaterialsTiers.BONE, 0, -3.0F);

    public static final Supplier<Item> FLINT_SWORD = registerSword("flint_sword", BetterMaterialsTiers.FLINT, 3, -2.4F);
    public static final Supplier<Item> FLINT_SHOVEL = registerShovel("flint_shovel", BetterMaterialsTiers.FLINT, 1.5F, -3.0F);
    public static final Supplier<Item> FLINT_PICKAXE = registerPickaxe("flint_pickaxe", BetterMaterialsTiers.FLINT, 1, -2.8F);
    public static final Supplier<Item> FLINT_AXE = registerAxe("flint_axe", BetterMaterialsTiers.FLINT, 6.0F, -3.2F);
    public static final Supplier<Item> FLINT_HOE = registerHoe("flint_hoe", BetterMaterialsTiers.FLINT, -1, -2.0F);

    public static final Supplier<Item> COPPER_SWORD = registerSword("copper_sword", BetterMaterialsTiers.COPPER, 3, -2.4F);
    public static final Supplier<Item> COPPER_SHOVEL = registerShovel("copper_shovel", BetterMaterialsTiers.COPPER, 1.5F, -3.0F);
    public static final Supplier<Item> COPPER_PICKAXE = registerPickaxe("copper_pickaxe", BetterMaterialsTiers.COPPER, 1, -2.8F);
    public static final Supplier<Item> COPPER_AXE = registerAxe("copper_axe", BetterMaterialsTiers.COPPER, 6.0F, -3.2F);
    public static final Supplier<Item> COPPER_HOE = registerHoe("copper_hoe", BetterMaterialsTiers.COPPER, -1, -2.0F);
    public static final Supplier<Item> COPPER_SHEARS = registerItem("copper_shears", () -> new ShearsItem(new Item.Properties().durability(158).component(net.minecraft.core.component.DataComponents.TOOL, ShearsItem.createToolProperties())));

    public static final Supplier<Item> EMERALD_SWORD = registerSword("emerald_sword", BetterMaterialsTiers.EMERALD, 3, -2.4F);
    public static final Supplier<Item> EMERALD_SHOVEL = registerShovel("emerald_shovel", BetterMaterialsTiers.EMERALD, 1.5F, -3.0F);
    public static final Supplier<Item> EMERALD_PICKAXE = registerPickaxe("emerald_pickaxe", BetterMaterialsTiers.EMERALD, 1, -2.8F);
    public static final Supplier<Item> EMERALD_AXE = registerAxe("emerald_axe", BetterMaterialsTiers.EMERALD, 5.5F, -3.1F);
    public static final Supplier<Item> EMERALD_HOE = registerHoe("emerald_hoe", BetterMaterialsTiers.EMERALD, -2, -1.0F);

    public static final Supplier<Item> AMETHYST_SWORD = registerSword("amethyst_sword", BetterMaterialsTiers.AMETHYST, 3, -2.4F);
    public static final Supplier<Item> AMETHYST_SHOVEL = registerShovel("amethyst_shovel", BetterMaterialsTiers.AMETHYST, 1.5F, -3.0F);
    public static final Supplier<Item> AMETHYST_PICKAXE = registerPickaxe("amethyst_pickaxe", BetterMaterialsTiers.AMETHYST, 1, -2.8F);
    public static final Supplier<Item> AMETHYST_AXE = registerAxe("amethyst_axe", BetterMaterialsTiers.AMETHYST, 5.0F, -3.0F);
    public static final Supplier<Item> AMETHYST_HOE = registerHoe("amethyst_hoe", BetterMaterialsTiers.AMETHYST, -3, 0.0F);

    public static final Supplier<Item> COPPER_HELMET = registerArmor("copper_helmet", BetterMaterialsArmorMaterials.COPPER, BetterMaterialsArmorMaterials.COPPER_DURABILITY, ArmorItem.Type.HELMET);
    public static final Supplier<Item> COPPER_CHESTPLATE = registerArmor("copper_chestplate", BetterMaterialsArmorMaterials.COPPER, BetterMaterialsArmorMaterials.COPPER_DURABILITY, ArmorItem.Type.CHESTPLATE);
    public static final Supplier<Item> COPPER_LEGGINGS = registerArmor("copper_leggings", BetterMaterialsArmorMaterials.COPPER, BetterMaterialsArmorMaterials.COPPER_DURABILITY, ArmorItem.Type.LEGGINGS);
    public static final Supplier<Item> COPPER_BOOTS = registerArmor("copper_boots", BetterMaterialsArmorMaterials.COPPER, BetterMaterialsArmorMaterials.COPPER_DURABILITY, ArmorItem.Type.BOOTS);

    public static final Supplier<Item> EMERALD_HELMET = registerArmor("emerald_helmet", BetterMaterialsArmorMaterials.EMERALD, BetterMaterialsArmorMaterials.EMERALD_DURABILITY, ArmorItem.Type.HELMET);
    public static final Supplier<Item> EMERALD_CHESTPLATE = registerArmor("emerald_chestplate", BetterMaterialsArmorMaterials.EMERALD, BetterMaterialsArmorMaterials.EMERALD_DURABILITY, ArmorItem.Type.CHESTPLATE);
    public static final Supplier<Item> EMERALD_LEGGINGS = registerArmor("emerald_leggings", BetterMaterialsArmorMaterials.EMERALD, BetterMaterialsArmorMaterials.EMERALD_DURABILITY, ArmorItem.Type.LEGGINGS);
    public static final Supplier<Item> EMERALD_BOOTS = registerArmor("emerald_boots", BetterMaterialsArmorMaterials.EMERALD, BetterMaterialsArmorMaterials.EMERALD_DURABILITY, ArmorItem.Type.BOOTS);

    public static final Supplier<Item> AMETHYST_HELMET = registerArmor("amethyst_helmet", BetterMaterialsArmorMaterials.AMETHYST, BetterMaterialsArmorMaterials.AMETHYST_DURABILITY, ArmorItem.Type.HELMET);
    public static final Supplier<Item> AMETHYST_CHESTPLATE = registerArmor("amethyst_chestplate", BetterMaterialsArmorMaterials.AMETHYST, BetterMaterialsArmorMaterials.AMETHYST_DURABILITY, ArmorItem.Type.CHESTPLATE);
    public static final Supplier<Item> AMETHYST_LEGGINGS = registerArmor("amethyst_leggings", BetterMaterialsArmorMaterials.AMETHYST, BetterMaterialsArmorMaterials.AMETHYST_DURABILITY, ArmorItem.Type.LEGGINGS);
    public static final Supplier<Item> AMETHYST_BOOTS = registerArmor("amethyst_boots", BetterMaterialsArmorMaterials.AMETHYST, BetterMaterialsArmorMaterials.AMETHYST_DURABILITY, ArmorItem.Type.BOOTS);

    public static final Supplier<Item> COPPER_HORSE_ARMOR = registerItem("copper_horse_armor", () -> new AnimalArmorItem(BetterMaterialsArmorMaterials.COPPER, AnimalArmorItem.BodyType.EQUESTRIAN, false, new Item.Properties().stacksTo(1)));
    public static final Supplier<Item> EMERALD_HORSE_ARMOR = registerItem("emerald_horse_armor", () -> new AnimalArmorItem(BetterMaterialsArmorMaterials.EMERALD, AnimalArmorItem.BodyType.EQUESTRIAN, false, new Item.Properties().stacksTo(1)));
    public static final Supplier<Item> AMETHYST_HORSE_ARMOR = registerItem("amethyst_horse_armor", () -> new AnimalArmorItem(BetterMaterialsArmorMaterials.AMETHYST, AnimalArmorItem.BodyType.EQUESTRIAN, false, new Item.Properties().stacksTo(1)));

    public static void init() {
        BetterMaterials.LOGGER.debug("Registering items for mod: " + BetterMaterials.MOD_ID);
    }

    private static <T extends Item> Supplier<T> registerItem(String pName, Supplier<T> pItem) {
        return Services.REGISTRY_HELPER.registerItem(BetterMaterials.id(pName), pItem);
    }

    private static Supplier<Item> registerSword(String pName, Tier pTier, int pAttackDamage, float pAttackSpeed) {
        return registerItem(pName, () -> new SwordItem(pTier, new Item.Properties().attributes(SwordItem.createAttributes(pTier, pAttackDamage, pAttackSpeed))));
    }

    private static Supplier<Item> registerShovel(String pName, Tier pTier, float pAttackDamage, float pAttackSpeed) {
        return registerItem(pName, () -> new ShovelItem(pTier, new Item.Properties().attributes(DiggerItem.createAttributes(pTier, pAttackDamage, pAttackSpeed))));
    }

    private static Supplier<Item> registerPickaxe(String pName, Tier pTier, int pAttackDamage, float pAttackSpeed) {
        return registerItem(pName, () -> new PickaxeItem(pTier, new Item.Properties().attributes(DiggerItem.createAttributes(pTier, pAttackDamage, pAttackSpeed))));
    }

    private static Supplier<Item> registerAxe(String pName, Tier pTier, float pAttackDamage, float pAttackSpeed) {
        return registerItem(pName, () -> new AxeItem(pTier, new Item.Properties().attributes(DiggerItem.createAttributes(pTier, pAttackDamage, pAttackSpeed))));
    }

    private static Supplier<Item> registerHoe(String pName, Tier pTier, int pAttackDamage, float pAttackSpeed) {
        return registerItem(pName, () -> new HoeItem(pTier, new Item.Properties().attributes(DiggerItem.createAttributes(pTier, pAttackDamage, pAttackSpeed))));
    }

    private static Supplier<Item> registerArmor(String pName, net.minecraft.core.Holder<ArmorMaterial> pMaterial, int pDurabilityMultiplier, ArmorItem.Type pType) {
        return registerItem(pName, () -> new ArmorItem(pMaterial, pType, new Item.Properties().durability(pType.getDurability(pDurabilityMultiplier))));
    }
}
