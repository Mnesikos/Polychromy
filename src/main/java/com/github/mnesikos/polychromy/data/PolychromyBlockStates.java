package com.github.mnesikos.polychromy.data;

import com.github.mnesikos.polychromy.Polychromy;
import com.github.mnesikos.polychromy.block.PolychromyBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.common.data.ExistingFileHelper;

public class PolychromyBlockStates extends BlockStateProvider {
    public PolychromyBlockStates(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Polychromy.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        ResourceLocation terracottaBricksLoc = modLoc("block/terracotta_bricks");
        simpleBlock(PolychromyBlocks.TERRACOTTA_BRICKS.get());
        stairsBlock(PolychromyBlocks.TERRACOTTA_BRICK_STAIRS.get(), terracottaBricksLoc);
        slabBlock(PolychromyBlocks.TERRACOTTA_BRICK_SLAB.get(), terracottaBricksLoc, terracottaBricksLoc);
        wallBlock(PolychromyBlocks.TERRACOTTA_BRICK_WALL.get(), terracottaBricksLoc);
        for (DyeColor dyeColor : DyeColor.values()) {
            ResourceLocation bricksLoc = modLoc("block/" + dyeColor.getName() + "_bricks");
            simpleBlock(PolychromyBlocks.DYED_TERRACOTTA_BRICKS.get(dyeColor.getName()).get());
            stairsBlock(PolychromyBlocks.DYED_TERRACOTTA_BRICK_STAIRS.get(dyeColor.getName()).get(), bricksLoc);
            slabBlock(PolychromyBlocks.DYED_TERRACOTTA_BRICK_SLAB.get(dyeColor.getName()).get(), bricksLoc, bricksLoc);
            wallBlock(PolychromyBlocks.DYED_TERRACOTTA_BRICK_WALL.get(dyeColor.getName()).get(), bricksLoc);
        }
    }
}
