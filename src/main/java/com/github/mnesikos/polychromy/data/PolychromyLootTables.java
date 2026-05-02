package com.github.mnesikos.polychromy.data;

import com.github.mnesikos.polychromy.Polychromy;
import com.github.mnesikos.polychromy.block.PolychromyBlocks;
import net.minecraft.data.loot.packs.VanillaBlockLoot;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Map;
import java.util.stream.Collectors;

public class PolychromyLootTables extends VanillaBlockLoot {
    @Override
    protected void generate() {
        dropSelf(PolychromyBlocks.TERRACOTTA_BRICKS.get());
        dropSelf(PolychromyBlocks.TERRACOTTA_BRICK_STAIRS.get());
        dropSelf(PolychromyBlocks.TERRACOTTA_BRICK_SLAB.get());
        dropSelf(PolychromyBlocks.TERRACOTTA_BRICK_WALL.get());
        for (DyeColor dyeColor : DyeColor.values()) {
            dropSelf(PolychromyBlocks.DYED_TERRACOTTA_BRICKS.get(dyeColor).get());
            dropSelf(PolychromyBlocks.DYED_TERRACOTTA_BRICK_STAIRS.get(dyeColor).get());
            add(PolychromyBlocks.DYED_TERRACOTTA_BRICK_SLAB.get(dyeColor).get(), this::createSlabItemTable);
            dropSelf(PolychromyBlocks.DYED_TERRACOTTA_BRICK_WALL.get(dyeColor).get());
        }
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ForgeRegistries.BLOCKS.getEntries().stream()
                .filter(e -> e.getKey().location().getNamespace().equals(Polychromy.MOD_ID))
                .map(Map.Entry::getValue)
                .collect(Collectors.toList());
    }
}
