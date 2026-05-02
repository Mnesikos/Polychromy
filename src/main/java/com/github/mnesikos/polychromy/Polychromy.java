package com.github.mnesikos.polychromy;

import com.github.mnesikos.polychromy.block.PolychromyBlocks;
import com.github.mnesikos.polychromy.data.*;
import com.ninni.dye_depot.registry.DDDyes;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Mod(Polychromy.MOD_ID)
public class Polychromy {
    public static final String MOD_ID = "polychromy";
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MOD_ID);
    public static final RegistryObject<CreativeModeTab> POLYCHROMY_TAB = CREATIVE_MODE_TABS.register("polychromy_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup." + MOD_ID))
            .icon(() -> PolychromyBlocks.DYED_TERRACOTTA_BRICKS.get(DyeColor.LIME.getName()).get().asItem().getDefaultInstance())
            .displayItems((parameters, output) -> PolychromyBlocks.ITEM_REGISTRAR.getEntries().forEach(item -> output.accept(item.get())))
            .build());

    public static List<DyeColor> SORTED_DYE_COLORS = new ArrayList<>() {{
        addAll(Arrays.stream(DyeColor.values()).toList());
        set(0, DyeColor.WHITE);
        set(1, DyeColor.LIGHT_GRAY);
        set(2, DyeColor.GRAY);
        set(3, DyeColor.BLACK);
        set(4, DyeColor.BROWN);
        set(5, DyeColor.RED);
        set(6, DyeColor.ORANGE);
        set(7, DyeColor.YELLOW);
        set(8, DyeColor.LIME);
        set(9, DyeColor.GREEN);
        set(10, DyeColor.CYAN);
        set(11, DyeColor.LIGHT_BLUE);
        set(12, DyeColor.BLUE);
        set(13, DyeColor.PURPLE);
        set(14, DyeColor.MAGENTA);
        set(15, DyeColor.PINK);
        if (ModList.get().isLoaded("dye_depot")) {
            set(5, DDDyes.MAROON.get());
            set(6, DDDyes.ROSE.get());
            set(7, DyeColor.RED);
            set(8, DDDyes.CORAL.get());
            set(9, DDDyes.GINGER.get());
            set(10, DyeColor.ORANGE);
            set(11, DDDyes.TAN.get());
            set(12, DDDyes.BEIGE.get());
            set(13, DyeColor.YELLOW);
            set(14, DDDyes.OLIVE.get());
            set(15, DDDyes.AMBER.get());
            set(16, DyeColor.LIME);
            set(17, DDDyes.FOREST.get());
            set(18, DyeColor.GREEN);
            set(19, DDDyes.VERDANT.get());
            set(20, DDDyes.TEAL.get());
            set(21, DyeColor.CYAN);
            set(22, DDDyes.AQUA.get());
            set(23, DDDyes.MINT.get());
            set(24, DyeColor.LIGHT_BLUE);
            set(25, DyeColor.BLUE);
            set(26, DDDyes.NAVY.get());
            set(27, DDDyes.SLATE.get());
            set(28, DDDyes.INDIGO.get());
            set(29, DyeColor.PURPLE);
            set(30, DyeColor.MAGENTA);
            set(31, DyeColor.PINK);
        }
    }};

    public Polychromy(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();

        modEventBus.addListener(this::gatherData);

        PolychromyBlocks.REGISTRAR.register(modEventBus);
        PolychromyBlocks.ITEM_REGISTRAR.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);

        context.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void gatherData(final GatherDataEvent event) {
        DataGenerator dataGenerator = event.getGenerator();
        PackOutput packOutput = dataGenerator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();

        dataGenerator.addProvider(event.includeClient(), new PolychromyBlockModels(packOutput, existingFileHelper));
        dataGenerator.addProvider(event.includeClient(), new PolychromyBlockStates(packOutput, existingFileHelper));
        dataGenerator.addProvider(event.includeClient(), new PolychromyItemModels(packOutput, existingFileHelper));
        dataGenerator.addProvider(event.includeClient(), new PolychromyLang(packOutput));

        PolychromyTags.PolychromyBlockTags blockTagsProvider = new PolychromyTags.PolychromyBlockTags(packOutput, event.getLookupProvider(), existingFileHelper);
        dataGenerator.addProvider(event.includeServer(), blockTagsProvider);
//        dataGenerator.addProvider(event.includeServer(), new PolychromyTags.PolychromyItemTags(packOutput, event.getLookupProvider(), blockTagsProvider, existingFileHelper));
        dataGenerator.addProvider(event.includeServer(), new LootTableProvider(packOutput, Collections.emptySet(),
                List.of(new LootTableProvider.SubProviderEntry(PolychromyLootTables::new, LootContextParamSets.BLOCK))));
//        dataGenerator.addProvider(event.includeServer(), new PolychromyRecipes(packOutput));
    }
}
