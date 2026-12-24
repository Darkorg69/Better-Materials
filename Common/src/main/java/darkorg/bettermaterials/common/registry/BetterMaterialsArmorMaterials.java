package darkorg.bettermaterials.common.registry;

import darkorg.bettermaterials.common.BetterMaterials;
import darkorg.bettermaterials.common.platform.Services;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.EnumMap;
import java.util.List;
import java.util.function.Supplier;

public final class BetterMaterialsArmorMaterials {
    /**
     * Durability multipliers, applied to {@link ArmorItem.Type#getDurability(int)} when the armor items are created.
     */
    public static final int COPPER_DURABILITY = 10;
    public static final int EMERALD_DURABILITY = 20;
    public static final int AMETHYST_DURABILITY = 25;

    public static final Holder<ArmorMaterial> COPPER = registerArmorMaterial("copper", 9, 0.0F, 0.0F, () -> Ingredient.of(Items.COPPER_INGOT), UtilHelper.defense(1, 5, 4, 1, 4));
    public static final Holder<ArmorMaterial> EMERALD = registerArmorMaterial("emerald", 10, 0.5F, 0.0F, () -> Ingredient.of(Items.EMERALD), UtilHelper.defense(2, 6, 5, 2, 8));
    public static final Holder<ArmorMaterial> AMETHYST = registerArmorMaterial("amethyst", 20, 1.0F, 0.0F, () -> Ingredient.of(Items.AMETHYST_SHARD), UtilHelper.defense(3, 7, 6, 3, 10));

    private static Holder<ArmorMaterial> registerArmorMaterial(String pName, int pEnchantmentValue, float pToughness, float pKnockbackResistance, Supplier<Ingredient> pRepairIngredient, EnumMap<ArmorItem.Type, Integer> pDefense) {
        return Services.REGISTRY_HELPER.registerArmorMaterial(BetterMaterials.id(pName), () -> new ArmorMaterial(
                pDefense,
                pEnchantmentValue,
                SoundEvents.ARMOR_EQUIP_IRON,
                pRepairIngredient,
                List.of(new ArmorMaterial.Layer(BetterMaterials.id(pName))),
                pToughness,
                pKnockbackResistance
        ));
    }

    private static final class UtilHelper {
        private static EnumMap<ArmorItem.Type, Integer> defense(int pHelmet, int pChestplate, int pLeggings, int pBoots, int pBody) {
            EnumMap<ArmorItem.Type, Integer> map = new EnumMap<>(ArmorItem.Type.class);
            map.put(ArmorItem.Type.HELMET, pHelmet);
            map.put(ArmorItem.Type.CHESTPLATE, pChestplate);
            map.put(ArmorItem.Type.LEGGINGS, pLeggings);
            map.put(ArmorItem.Type.BOOTS, pBoots);
            map.put(ArmorItem.Type.BODY, pBody);
            return map;
        }
    }
}
