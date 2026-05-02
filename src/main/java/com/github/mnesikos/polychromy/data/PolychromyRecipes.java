package com.github.mnesikos.polychromy.data;

import com.github.mnesikos.polychromy.block.PolychromyBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;

import java.util.function.Consumer;

public class PolychromyRecipes extends RecipeProvider {
    public PolychromyRecipes(PackOutput packOutput) {
        super(packOutput);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> consumer) {
        ItemLike terracottaBricks = PolychromyBlocks.TERRACOTTA_BRICKS.get();
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, terracottaBricks, 8)
                .define('#', Blocks.BRICKS).pattern("###").pattern("# #").pattern("###")
                .group("stained_bricks").unlockedBy("has_bricks", has(Blocks.BRICKS)).save(consumer);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, Blocks.BRICKS, 8)
                .define('#', terracottaBricks).pattern("###").pattern("# #").pattern("###")
                .group("stained_bricks").unlockedBy("has_terracotta_bricks", has(terracottaBricks))
                .save(consumer, "terracotta_bricks_to_bricks");
        stairBuilder(PolychromyBlocks.TERRACOTTA_BRICK_STAIRS.get(), Ingredient.of(terracottaBricks)).unlockedBy(getHasName(terracottaBricks), has(terracottaBricks)).save(consumer);
        slab(consumer, RecipeCategory.BUILDING_BLOCKS, PolychromyBlocks.TERRACOTTA_BRICK_SLAB.get(), terracottaBricks);
        wall(consumer, RecipeCategory.DECORATIONS, PolychromyBlocks.TERRACOTTA_BRICK_WALL.get(), terracottaBricks);

        for (DyeColor dyeColor : DyeColor.values()) {
            ItemLike dyedBricks = PolychromyBlocks.DYED_TERRACOTTA_BRICKS.get(dyeColor).get();
            coloredBricksFromBricksAndDye(consumer, dyedBricks, DyeItem.byColor(dyeColor));
            stairBuilder(PolychromyBlocks.DYED_TERRACOTTA_BRICK_STAIRS.get(dyeColor).get(), Ingredient.of(dyedBricks)).unlockedBy(getHasName(dyedBricks), has(dyedBricks)).save(consumer);
            slab(consumer, RecipeCategory.BUILDING_BLOCKS, PolychromyBlocks.DYED_TERRACOTTA_BRICK_SLAB.get(dyeColor).get(), dyedBricks);
            wall(consumer, RecipeCategory.DECORATIONS, PolychromyBlocks.DYED_TERRACOTTA_BRICK_WALL.get(dyeColor).get(), dyedBricks);
        }
    }

    protected static void coloredBricksFromBricksAndDye(Consumer<FinishedRecipe> consumer, ItemLike result, ItemLike dye) {
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, result, 8)
                .define('#', Blocks.BRICKS).define('X', dye)
                .pattern("###").pattern("#X#").pattern("###")
                .group("stained_bricks").unlockedBy("has_bricks", has(Blocks.BRICKS)).save(consumer);
    }
}
