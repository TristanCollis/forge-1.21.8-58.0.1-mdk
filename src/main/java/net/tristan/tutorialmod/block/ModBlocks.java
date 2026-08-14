package net.tristan.tutorialmod.block;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.tristan.tutorialmod.TutorialMod;
import net.tristan.tutorialmod.item.ModItems;

import java.util.function.Function;
import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, TutorialMod.MOD_ID);


    public static final RegistryObject<Block> BASALT_BRICKS = registerBlock(
            "basalt_bricks",
            (properties) -> new Block(properties.strength(2f).requiresCorrectToolForDrops().sound(SoundType.STONE))
    );


    public static final RegistryObject<SlabBlock> BASALT_SLAB = registerBlock(
            "basalt_slab",
            (properties) -> new SlabBlock(Blocks.BASALT.properties())
    );


    public static final RegistryObject<StairBlock> DEEPSLATE_STAIRS = registerBlock(
            "deepslate_stairs",
            (properties) -> new StairBlock(ModBlocks.BASALT_BRICKS.get().defaultBlockState(), properties)
    );


    public static final RegistryObject<SlabBlock> DEEPSLATE_SLAB = registerBlock(
            "deepslate_slab",
            (properties) -> new SlabBlock(Blocks.DEEPSLATE.properties())
    );


    public static final RegistryObject<WallBlock> STONE_WALL = registerBlock(
            "stone_wall",
            (properties) -> new WallBlock(Blocks.STONE.properties())
    );

    public static final RegistryObject<SlabBlock> DIRT_SLAB = registerBlock(
            "dirt_slab",
            (properties) -> new SlabBlock(Blocks.DIRT.properties())
    );

    public static final RegistryObject<Block> BLUE_MOSS_BLOCK = registerBlock(
            "blue_moss_block",
            (properties) -> new Block(Blocks.MOSS_BLOCK.properties())
    );


    private static <T extends Block> RegistryObject<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function) {
        RegistryObject<T> toReturn = BLOCKS.register(name,
                () -> function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, name)))));
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, name))).useBlockDescriptionPrefix()));
    }

    public static void register(BusGroup busGroup) {
        BLOCKS.register(busGroup);
    }
}
