package net.tristan.tutorialmod.potion;


import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.tristan.tutorialmod.TutorialMod;

public class ModPotions {
    public static final DeferredRegister<Potion> POTIONS =
            DeferredRegister.create(ForgeRegistries.POTIONS, TutorialMod.MOD_ID);

    public static final RegistryObject<Potion> BLINDNESS =
            POTIONS.register(
                    "potion_of_blindness",
                    () -> new Potion(
                            "potion_of_blindness",
                            new MobEffectInstance(
                                    MobEffects.BLINDNESS,
                                    3600,
                                    0,
                                    false,
                                    true
                            )
                    )
            );

    public static void register(BusGroup busGroup) {
        POTIONS.register(busGroup);
    }
}
