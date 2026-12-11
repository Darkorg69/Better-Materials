package darkorg.bettermaterials.common.registry;

import net.minecraft.world.item.Item;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

import static darkorg.bettermaterials.common.registry.BetterMaterialsItems.*;

public final class ModReference {
    public static final List<Supplier<Item>> SWORDS = Arrays.asList(BONE_SWORD, FLINT_SWORD, COPPER_SWORD, EMERALD_SWORD, AMETHYST_SWORD);

    public static final List<Supplier<Item>> COPPER_ARMOR = Arrays.asList(COPPER_HELMET, COPPER_CHESTPLATE, COPPER_LEGGINGS, COPPER_BOOTS);
    public static final List<Supplier<Item>> EMERALD_ARMOR = Arrays.asList(EMERALD_HELMET, EMERALD_CHESTPLATE, EMERALD_LEGGINGS, EMERALD_BOOTS);
    public static final List<Supplier<Item>> AMETHYST_ARMOR = Arrays.asList(AMETHYST_HELMET, AMETHYST_CHESTPLATE, AMETHYST_LEGGINGS, AMETHYST_BOOTS);

    public static final List<Supplier<Item>> BONE_TOOLS = Arrays.asList(BONE_SHOVEL, BONE_PICKAXE, BONE_AXE, BONE_HOE);
    public static final List<Supplier<Item>> FLINT_TOOLS = Arrays.asList(FLINT_SHOVEL, FLINT_PICKAXE, FLINT_AXE, FLINT_HOE);
    public static final List<Supplier<Item>> COPPER_TOOLS = Arrays.asList(COPPER_SHOVEL, COPPER_PICKAXE, COPPER_AXE, COPPER_HOE);
    public static final List<Supplier<Item>> EMERALD_TOOLS = Arrays.asList(EMERALD_SHOVEL, EMERALD_PICKAXE, EMERALD_AXE, EMERALD_HOE);
    public static final List<Supplier<Item>> AMETHYST_TOOLS = Arrays.asList(AMETHYST_SHOVEL, AMETHYST_PICKAXE, AMETHYST_AXE, AMETHYST_HOE);
}
