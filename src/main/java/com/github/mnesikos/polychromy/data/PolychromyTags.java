package com.github.mnesikos.polychromy.data;

import com.github.mnesikos.polychromy.Polychromy;
import com.github.mnesikos.polychromy.block.PolychromyBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.DyeColor;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class PolychromyTags {
    public static class PolychromyBlockTags extends BlockTagsProvider {
        public PolychromyBlockTags(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
            super(output, lookupProvider, Polychromy.MOD_ID, existingFileHelper);
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(PolychromyBlocks.TERRACOTTA_BRICKS.get(), PolychromyBlocks.TERRACOTTA_BRICK_STAIRS.get(), PolychromyBlocks.TERRACOTTA_BRICK_SLAB.get());
            tag(BlockTags.STAIRS).add(PolychromyBlocks.TERRACOTTA_BRICK_STAIRS.get());
            tag(BlockTags.SLABS).add(PolychromyBlocks.TERRACOTTA_BRICK_SLAB.get());
            tag(BlockTags.WALLS).add(PolychromyBlocks.TERRACOTTA_BRICK_WALL.get());
            for (DyeColor dyeColor : DyeColor.values()) {
                tag(BlockTags.MINEABLE_WITH_PICKAXE)
                        .add(PolychromyBlocks.DYED_TERRACOTTA_BRICKS.get(dyeColor.getName()).get())
                        .add(PolychromyBlocks.DYED_TERRACOTTA_BRICK_STAIRS.get(dyeColor.getName()).get())
                        .add(PolychromyBlocks.DYED_TERRACOTTA_BRICK_SLAB.get(dyeColor.getName()).get());
                tag(BlockTags.STAIRS)
                        .add(PolychromyBlocks.DYED_TERRACOTTA_BRICK_STAIRS.get(dyeColor.getName()).get());
                tag(BlockTags.SLABS)
                        .add(PolychromyBlocks.DYED_TERRACOTTA_BRICK_SLAB.get(dyeColor.getName()).get());
                tag(BlockTags.WALLS)
                        .add(PolychromyBlocks.DYED_TERRACOTTA_BRICK_WALL.get(dyeColor.getName()).get());
            }
        }
    }
}
