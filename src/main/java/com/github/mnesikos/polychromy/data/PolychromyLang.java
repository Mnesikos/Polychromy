package com.github.mnesikos.polychromy.data;

import com.github.mnesikos.polychromy.Polychromy;
import com.github.mnesikos.polychromy.block.PolychromyBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.DyeColor;
import net.minecraftforge.common.data.LanguageProvider;

import java.util.Map;

public class PolychromyLang extends LanguageProvider {
    public PolychromyLang(PackOutput output) {
        super(output, Polychromy.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        add("itemGroup.polychromy", "Polychromy");

        add(PolychromyBlocks.TERRACOTTA_BRICKS.get(), "Terracotta Bricks");
        add(PolychromyBlocks.TERRACOTTA_BRICK_STAIRS.get(), "Terracotta Brick Stairs");
        add(PolychromyBlocks.TERRACOTTA_BRICK_SLAB.get(), "Terracotta Brick Slab");
        add(PolychromyBlocks.TERRACOTTA_BRICK_WALL.get(), "Terracotta Brick Wall");

        Map<String, String> dyeDepotLoc = Map.ofEntries(
                Map.entry("color.minecraft.maroon", "Maroon"),
                Map.entry("color.minecraft.rose", "Rose"),
                Map.entry("color.minecraft.coral", "Coral"),
                Map.entry("color.minecraft.indigo", "Indigo"),
                Map.entry("color.minecraft.navy", "Navy"),
                Map.entry("color.minecraft.slate", "Slate"),
                Map.entry("color.minecraft.olive", "Olive"),
                Map.entry("color.minecraft.amber", "Amber"),
                Map.entry("color.minecraft.beige", "Beige"),
                Map.entry("color.minecraft.teal", "Teal"),
                Map.entry("color.minecraft.mint", "Mint"),
                Map.entry("color.minecraft.aqua", "Aqua"),
                Map.entry("color.minecraft.verdant", "Verdant"),
                Map.entry("color.minecraft.forest", "Forest"),
                Map.entry("color.minecraft.ginger", "Ginger"),
                Map.entry("color.minecraft.tan", "Tan")
        );

        for (DyeColor dyeColor : DyeColor.values()) {
            String colorName = Component.translatable("color.minecraft." + dyeColor.getName()).getString();
            if (dyeDepotLoc.containsKey(colorName)) colorName = dyeDepotLoc.get(colorName);
            add(PolychromyBlocks.DYED_TERRACOTTA_BRICKS.get(dyeColor.getName()).get(), colorName + " Bricks");
            add(PolychromyBlocks.DYED_TERRACOTTA_BRICK_STAIRS.get(dyeColor.getName()).get(), colorName + " Brick Stairs");
            add(PolychromyBlocks.DYED_TERRACOTTA_BRICK_SLAB.get(dyeColor.getName()).get(), colorName + " Brick Slab");
            add(PolychromyBlocks.DYED_TERRACOTTA_BRICK_WALL.get(dyeColor.getName()).get(), colorName + " Brick Wall");
        }
    }
}
