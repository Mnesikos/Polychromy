package com.github.mnesikos.polychromy.data;

import com.github.mnesikos.polychromy.Polychromy;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.DyeColor;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;

public class PolychromyItemModels extends ItemModelProvider {
    public PolychromyItemModels(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Polychromy.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        withExistingParent("terracotta_bricks", modLoc(BLOCK_FOLDER + "/terracotta_bricks"));
        withExistingParent("terracotta_brick_stairs", modLoc(BLOCK_FOLDER + "/terracotta_brick_stairs"));
        withExistingParent("terracotta_brick_slab", modLoc(BLOCK_FOLDER + "/terracotta_brick_slab"));
        withExistingParent("terracotta_brick_wall", modLoc(BLOCK_FOLDER + "/terracotta_brick_wall_inventory"));
        for (DyeColor dyeColor : DyeColor.values()) {
            withExistingParent(dyeColor.getName() + "_bricks", modLoc(BLOCK_FOLDER + "/" + dyeColor.getName() + "_bricks"));
            withExistingParent(dyeColor.getName() + "_brick_stairs", modLoc(BLOCK_FOLDER + "/" + dyeColor.getName() + "_brick_stairs"));
            withExistingParent(dyeColor.getName() + "_brick_slab", modLoc(BLOCK_FOLDER + "/" + dyeColor.getName() + "_brick_slab"));
            withExistingParent(dyeColor.getName() + "_brick_wall", modLoc(BLOCK_FOLDER + "/" + dyeColor.getName() + "_brick_wall_inventory"));
        }
    }
}
