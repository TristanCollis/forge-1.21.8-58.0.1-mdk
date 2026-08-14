package net.tristan.tutorialmod.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.tristan.tutorialmod.TutorialMod;


import static net.minecraft.world.item.Items.BUCKET;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, TutorialMod.MOD_ID);


    public static final RegistryObject<Item> CAKE_BATTER
            = ITEMS.register(
                    "cake_batter",
            () -> new Item(
                    new Item.Properties().stacksTo(1).usingConvertsTo(BUCKET).craftRemainder(BUCKET)
                            .setId(ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, "cake_batter")))

            )
    );


    public static void register(BusGroup busGroup) {
        ITEMS.register(busGroup);
    }


}
