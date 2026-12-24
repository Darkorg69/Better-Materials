package darkorg.bettermaterials.common.registry;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;

import com.google.common.base.Suppliers;

import java.util.function.Supplier;

public enum BetterMaterialsTiers implements Tier {
    BONE(0, 59, 2.0F, 0.0F, 15, BlockTags.INCORRECT_FOR_WOODEN_TOOL, () -> Ingredient.of(Items.BONE)),
    FLINT(1, 131, 4.0F, 1.0F, 5, BlockTags.INCORRECT_FOR_STONE_TOOL, () -> Ingredient.of(Items.FLINT)),
    COPPER(1, 191, 5.0F, 1.5F, 12, BlockTags.INCORRECT_FOR_STONE_TOOL, () -> Ingredient.of(Items.COPPER_INGOT)),
    EMERALD(2, 521, 7.0F, 2.5F, 8, BlockTags.INCORRECT_FOR_IRON_TOOL, () -> Ingredient.of(Items.EMERALD)),
    AMETHYST(2, 781, 9.0F, 2.5F, 15, BlockTags.INCORRECT_FOR_IRON_TOOL, () -> Ingredient.of(Items.AMETHYST_SHARD));

    private final int level;
    private final int uses;
    private final float speed;
    private final float damage;
    private final int enchantmentValue;
    private final TagKey<Block> incorrectBlocksForDrops;
    private final Supplier<Ingredient> repairIngredient;

    BetterMaterialsTiers(int pLevel, int pUses, float pSpeed, float pDamage, int pEnchantmentValue, TagKey<Block> pIncorrectBlocksForDrops, Supplier<Ingredient> pRepairIngredient) {
        this.level = pLevel;
        this.uses = pUses;
        this.speed = pSpeed;
        this.damage = pDamage;
        this.enchantmentValue = pEnchantmentValue;
        this.incorrectBlocksForDrops = pIncorrectBlocksForDrops;
        this.repairIngredient = Suppliers.memoize(pRepairIngredient::get);
    }

    @Override
    public int getUses() {
        return this.uses;
    }

    @Override
    public float getSpeed() {
        return this.speed;
    }

    @Override
    public float getAttackDamageBonus() {
        return this.damage;
    }

    @Override
    public @NotNull TagKey<Block> getIncorrectBlocksForDrops() {
        return this.incorrectBlocksForDrops;
    }

    @Override
    public int getEnchantmentValue() {
        return this.enchantmentValue;
    }

    @NotNull
    @Override
    public Ingredient getRepairIngredient() {
        return this.repairIngredient.get();
    }

    /**
     * Kept for reference: the mining level the tier used to expose before 1.21.
     */
    public int getLevel() {
        return this.level;
    }
}
