package net.tristan.tutorialmod.recipes.brewing;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraftforge.common.brewing.IBrewingRecipe;
import net.minecraftforge.event.brewing.BrewingRecipeRegisterEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.tristan.tutorialmod.TutorialMod;
import net.tristan.tutorialmod.potion.ModPotions;

@Mod.EventBusSubscriber(modid = TutorialMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class BlindnessPotionBrewingRecipe {
    @SubscribeEvent
    public static void init(BrewingRecipeRegisterEvent event) {
        PotionBrewing.Builder builder = event.getBuilder();
        builder.addMix(Potions.MUNDANE, Items.INK_SAC, ModPotions.BLINDNESS.getHolder().get());
        builder.addMix(Potions.AWKWARD, Items.INK_SAC, Potions.AWKWARD);
        builder.addMix(Potions.WATER, Items.INK_SAC, Potions.WATER);
    }
}
