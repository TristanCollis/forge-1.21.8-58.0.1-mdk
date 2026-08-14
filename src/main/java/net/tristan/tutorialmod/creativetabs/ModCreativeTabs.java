package net.tristan.tutorialmod.creativetabs;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.tristan.tutorialmod.TutorialMod;
import net.tristan.tutorialmod.block.ModBlocks;
import net.tristan.tutorialmod.item.ModItems;
import net.tristan.tutorialmod.potion.ModPotions;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TutorialMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> TUTORIAL_MOD_ITEMS_TAB =
            CREATIVE_MODE_TABS.register(
                    "tutorial_mod_items_tab",
                    () -> CreativeModeTab.builder()
                            .displayItems(
                                    (itemDisplayParameters, output) -> {
                                        output.accept(ModItems.CAKE_BATTER.get());
                                        output.accept(ModBlocks.BLUE_MOSS_BLOCK.get());
                                        output.accept(ModBlocks.DEEPSLATE_SLAB.get());
                                        output.accept(ModBlocks.DEEPSLATE_STAIRS.get());
                                    }
                            )
                            .build()
                    );

    public static void register(BusGroup busGroup) {
        CREATIVE_MODE_TABS.register(busGroup);
    }
}
