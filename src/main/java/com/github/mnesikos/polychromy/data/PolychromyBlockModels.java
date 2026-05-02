package com.github.mnesikos.polychromy.data;

import com.github.mnesikos.polychromy.Polychromy;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraftforge.client.model.generators.BlockModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;

public class PolychromyBlockModels extends BlockModelProvider {
    public PolychromyBlockModels(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Polychromy.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        cubeAll("terracotta_bricks", modLoc(BLOCK_FOLDER + "/terracotta_bricks"));
        wallInventory("terracotta_brick_wall_inventory", modLoc(BLOCK_FOLDER + "/terracotta_bricks"));
        for (DyeColor dyeColor : DyeColor.values()) {
            ResourceLocation bricksLoc = modLoc(BLOCK_FOLDER + "/" + dyeColor.getName() + "_bricks");
            cubeAll(dyeColor.getName() + "_bricks", bricksLoc);
            wallInventory(dyeColor.getName() + "_brick_wall_inventory", bricksLoc);
        }
    }
}
