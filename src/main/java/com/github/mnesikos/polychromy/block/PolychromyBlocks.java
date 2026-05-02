package com.github.mnesikos.polychromy.block;

import com.github.mnesikos.polychromy.Polychromy;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class PolychromyBlocks {
    public static final DeferredRegister<Block> REGISTRAR = DeferredRegister.create(ForgeRegistries.BLOCKS, Polychromy.MOD_ID);
    public static final DeferredRegister<Item> ITEM_REGISTRAR = DeferredRegister.create(ForgeRegistries.ITEMS, Polychromy.MOD_ID);

    public static final RegistryObject<Block> TERRACOTTA_BRICKS = registerWithItem("terracotta_bricks", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.0F, 6.0F)));
    public static final Map<String, RegistryObject<Block>> DYED_TERRACOTTA_BRICKS = new HashMap<>();
    public static final RegistryObject<StairBlock> TERRACOTTA_BRICK_STAIRS = registerWithItem("terracotta_brick_stairs", () -> new StairBlock(() -> TERRACOTTA_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.copy(TERRACOTTA_BRICKS.get())));
    public static final Map<String, RegistryObject<StairBlock>> DYED_TERRACOTTA_BRICK_STAIRS = new HashMap<>();
    public static final RegistryObject<SlabBlock> TERRACOTTA_BRICK_SLAB = registerWithItem("terracotta_brick_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.0F, 6.0F)));
    public static final Map<String, RegistryObject<SlabBlock>> DYED_TERRACOTTA_BRICK_SLAB = new HashMap<>();
    public static final RegistryObject<WallBlock> TERRACOTTA_BRICK_WALL = registerWithItem("terracotta_brick_wall", () -> new WallBlock(BlockBehaviour.Properties.copy(TERRACOTTA_BRICKS.get()).forceSolidOn()));
    public static final Map<String, RegistryObject<WallBlock>> DYED_TERRACOTTA_BRICK_WALL = new HashMap<>();

    static {
        for (DyeColor dyeColor : Polychromy.SORTED_DYE_COLORS) {
            DYED_TERRACOTTA_BRICKS.put(dyeColor.getName(), registerWithItem(dyeColor.getName() + "_bricks", () -> new Block(BlockBehaviour.Properties.of().mapColor(dyeColor.getMapColor()).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.0F, 6.0F))));
            DYED_TERRACOTTA_BRICK_STAIRS.put(dyeColor.getName(), registerWithItem(dyeColor.getName() + "_brick_stairs", () -> new StairBlock(() -> DYED_TERRACOTTA_BRICKS.get(dyeColor.getName()).get().defaultBlockState(), BlockBehaviour.Properties.copy(DYED_TERRACOTTA_BRICKS.get(dyeColor.getName()).get()))));
            DYED_TERRACOTTA_BRICK_SLAB.put(dyeColor.getName(), registerWithItem(dyeColor.getName() + "_brick_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(dyeColor.getMapColor()).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.0F, 6.0F))));
            DYED_TERRACOTTA_BRICK_WALL.put(dyeColor.getName(), registerWithItem(dyeColor.getName() + "_brick_wall", () -> new WallBlock(BlockBehaviour.Properties.copy(DYED_TERRACOTTA_BRICKS.get(dyeColor.getName()).get()).forceSolidOn())));
        }
    }

    private static <T extends Block> RegistryObject<T> registerWithItem(String name, Supplier<T> block) {
        RegistryObject<T> registryObject = REGISTRAR.register(name, block);
        ITEM_REGISTRAR.register(name, () -> new BlockItem(registryObject.get(), new Item.Properties()));
        return registryObject;
    }
}
