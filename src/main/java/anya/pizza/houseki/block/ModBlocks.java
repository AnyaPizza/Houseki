package anya.pizza.houseki.block;

import anya.pizza.houseki.Houseki;
import anya.pizza.houseki.block.custom.CrusherBlock;
import anya.pizza.houseki.block.custom.FoundryBlock;
import anya.pizza.houseki.block.custom.GypsumPowderBlock;
import anya.pizza.houseki.block.custom.HydroCrafterBlock;
import net.minecraft.references.BlockItemIds;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.item.BlockItem;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.resources.Identifier;
import net.minecraft.core.BlockPos;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.BlockGetter;
import org.jspecify.annotations.NonNull;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;

import static net.minecraft.world.level.block.Blocks.CONCRETE;
import static net.minecraft.world.level.block.Blocks.register;


public class ModBlocks {
    private static final Map<Identifier, Block> BLOCK_ITEMS = new LinkedHashMap<>();
    //Adds Block
    public static final Block BLOCK_OF_PINKU = registerBlock("block_of_pinku",
            properties -> new Block(properties.mapColor(MapColor.COLOR_PINK).instrument(NoteBlockInstrument.IRON_XYLOPHONE).requiresCorrectToolForDrops().strength(5, 1000).sound(BlockSoundSets.METAL)));

    public static final Block BLOCK_OF_RAINBOW_PYRITE = registerBlock("block_of_rainbow_pyrite",
            properties -> new Block(properties.mapColor(MapColor.COLOR_LIGHT_BLUE).instrument(NoteBlockInstrument.IRON_XYLOPHONE).requiresCorrectToolForDrops().strength(5, 6).sound(BlockSoundSets.METAL)));

    public static final Block BLOCK_OF_TUNGSTEN_B = registerBlock("block_of_tungsten_b",
            properties -> new Block(properties.mapColor(MapColor.CLAY).instrument(NoteBlockInstrument.IRON_XYLOPHONE).requiresCorrectToolForDrops().strength(10, 1000).sound(BlockSoundSets.METAL)));

    public static final Block BLOCK_OF_ALUMINUM = registerBlock("block_of_aluminum",
            properties -> new Block(properties.mapColor(MapColor.SNOW).instrument(NoteBlockInstrument.IRON_XYLOPHONE).requiresCorrectToolForDrops().strength(8, 500).sound(BlockSoundSets.METAL)));

    public static final Block BLOCK_OF_SAPPHIRE = registerBlock("block_of_sapphire",
            properties -> new Block(properties.mapColor(MapColor.COLOR_BLUE).requiresCorrectToolForDrops().strength(9, 500).sound(BlockSoundSets.NETHERITE_BLOCK)));

    public static final Block BLOCK_OF_JADEITE = registerBlock("block_of_jadeite",
            properties -> new Block(properties.mapColor(MapColor.GRASS).requiresCorrectToolForDrops().strength(5, 6).sound(BlockSoundSets.METAL)));

    public static final Block BLOCK_OF_PLATINUM = registerBlock("block_of_platinum",
            properties -> new Block(properties.mapColor(MapColor.TERRACOTTA_LIGHT_GRAY).requiresCorrectToolForDrops().strength(5, 6).sound(BlockSoundSets.METAL)));

    public static final Block LIMESTONE = registerBlock("limestone",
            properties -> new Block(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block LIMESTONE_BRICKS = registerBlock("limestone_bricks",
            properties -> new Block(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block POLISHED_LIMESTONE = registerBlock("polished_limestone",
            properties -> new Block(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block CHISELED_LIMESTONE = registerBlock("chiseled_limestone",
            properties -> new Block(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block SLATE = registerBlock("slate",
            properties -> new Block(properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block SLATE_TILES = registerBlock("slate_tiles",
            properties -> new Block(properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block POLISHED_SLATE = registerBlock("polished_slate",
            properties -> new Block(properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block CHISELED_SLATE = registerBlock("chiseled_slate",
            properties -> new Block(properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block BLOCK_OF_STEEL = registerBlock("block_of_steel",
            properties -> new Block(properties.mapColor(MapColor.CLAY).instrument(NoteBlockInstrument.IRON_XYLOPHONE).requiresCorrectToolForDrops().strength(4.5F, 5.5F).sound(BlockSoundSets.METAL)));

    public static final Block BLOCK_OF_CAST_STEEL = registerBlock("block_of_cast_steel",
            properties -> new Block(properties.mapColor(MapColor.CLAY).instrument(NoteBlockInstrument.IRON_XYLOPHONE).requiresCorrectToolForDrops().strength(5.5F, 6.5F).sound(BlockSoundSets.METAL)));

    public static final Block BAUXITE = registerBlock("bauxite",
            properties -> new Block(properties.mapColor(MapColor.COLOR_BROWN).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.25F, 4.2F)));

    public static final Block METEORIC_IRON = registerBlock("meteoric_iron",
            properties -> new Block(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.DRAGON).requiresCorrectToolForDrops().strength(50F, 1200F)));

    public static final Block BLOCK_OF_METEORIC_IRON = registerBlock("block_of_meteoric_iron",
            properties -> new Block(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.DRAGON).requiresCorrectToolForDrops().strength(50F, 1200F)));

    public static final Block SUGILITE_BLOCK = registerBlock("sugilite_block",
            properties -> new Block(properties.mapColor(MapColor.COLOR_PURPLE).instrument(NoteBlockInstrument.IRON_XYLOPHONE).requiresCorrectToolForDrops().strength(7F, 8F)));

    public static final Block BISMUTH_BLOCK = registerBlock("bismuth_block",
            properties -> new Block(properties.mapColor(MapColor.COLOR_LIGHT_BLUE).instrument(NoteBlockInstrument.IRON_XYLOPHONE).requiresCorrectToolForDrops().strength(4F, 4F)));

    public static final Block GYPSUM = registerBlock("gypsum",
            properties -> new Block(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block GYPSUM_BRICKS = registerBlock("gypsum_bricks",
            properties -> new Block(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block POLISHED_GYPSUM = registerBlock("polished_gypsum",
            properties -> new Block(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block CHISELED_GYPSUM = registerBlock("chiseled_gypsum",
            properties -> new Block(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block BLACK_GYPSUM = registerBlock("black_gypsum",
            properties -> new Block(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block BLACK_GYPSUM_POWDER = registerBlock("black_gypsum_powder",
            properties -> new GypsumPowderBlock(properties.mapColor(MapColor.COLOR_BLACK).instrument(NoteBlockInstrument.SNARE).sound(BlockSoundSets.SAND).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block BLUE_GYPSUM = registerBlock("blue_gypsum",
            properties -> new Block(properties.mapColor(MapColor.COLOR_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block BLUE_GYPSUM_POWDER = registerBlock("blue_gypsum_powder",
            properties -> new GypsumPowderBlock(properties.mapColor(MapColor.COLOR_BLUE).instrument(NoteBlockInstrument.SNARE).sound(BlockSoundSets.SAND).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block BROWN_GYPSUM = registerBlock("brown_gypsum",
            properties -> new Block(properties.mapColor(MapColor.COLOR_BROWN).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block BROWN_GYPSUM_POWDER = registerBlock("brown_gypsum_powder",
            properties -> new GypsumPowderBlock(properties.mapColor(MapColor.COLOR_BROWN).instrument(NoteBlockInstrument.SNARE).sound(BlockSoundSets.SAND).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block CYAN_GYPSUM = registerBlock("cyan_gypsum",
            properties -> new Block(properties.mapColor(MapColor.COLOR_CYAN).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block CYAN_GYPSUM_POWDER = registerBlock("cyan_gypsum_powder",
            properties -> new GypsumPowderBlock(properties.mapColor(MapColor.COLOR_CYAN).instrument(NoteBlockInstrument.SNARE).sound(BlockSoundSets.SAND).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block GRAY_GYPSUM = registerBlock("gray_gypsum",
            properties -> new Block(properties.mapColor(MapColor.COLOR_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block GRAY_GYPSUM_POWDER = registerBlock("gray_gypsum_powder",
            properties -> new GypsumPowderBlock(properties.mapColor(MapColor.COLOR_GRAY).instrument(NoteBlockInstrument.SNARE).sound(BlockSoundSets.SAND).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block GREEN_GYPSUM = registerBlock("green_gypsum",
            properties -> new Block(properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block GREEN_GYPSUM_POWDER = registerBlock("green_gypsum_powder",
            properties -> new GypsumPowderBlock(properties.mapColor(MapColor.COLOR_GREEN).instrument(NoteBlockInstrument.SNARE).sound(BlockSoundSets.SAND).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block LIGHT_BLUE_GYPSUM = registerBlock("light_blue_gypsum",
            properties -> new Block(properties.mapColor(MapColor.COLOR_LIGHT_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block LIGHT_BLUE_GYPSUM_POWDER = registerBlock("light_blue_gypsum_powder",
            properties -> new GypsumPowderBlock(properties.mapColor(MapColor.COLOR_LIGHT_BLUE).instrument(NoteBlockInstrument.SNARE).sound(BlockSoundSets.SAND).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block LIGHT_GRAY_GYPSUM = registerBlock("light_gray_gypsum",
            properties -> new Block(properties.mapColor(MapColor.COLOR_LIGHT_GRAY).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block LIGHT_GRAY_GYPSUM_POWDER = registerBlock("light_gray_gypsum_powder",
            properties -> new GypsumPowderBlock(properties.mapColor(MapColor.COLOR_LIGHT_GRAY).instrument(NoteBlockInstrument.SNARE).sound(BlockSoundSets.SAND).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block LIME_GYPSUM = registerBlock("lime_gypsum",
            properties -> new Block(properties.mapColor(MapColor.COLOR_LIGHT_GREEN).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block LIME_GYPSUM_POWDER = registerBlock("lime_gypsum_powder",
            properties -> new GypsumPowderBlock(properties.mapColor(MapColor.COLOR_LIGHT_GREEN).instrument(NoteBlockInstrument.SNARE).sound(BlockSoundSets.SAND).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block MAGENTA_GYPSUM = registerBlock("magenta_gypsum",
            properties -> new Block(properties.mapColor(MapColor.COLOR_MAGENTA).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block MAGENTA_GYPSUM_POWDER = registerBlock("magenta_gypsum_powder",
            properties -> new GypsumPowderBlock(properties.mapColor(MapColor.COLOR_MAGENTA).instrument(NoteBlockInstrument.SNARE).sound(BlockSoundSets.SAND).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block ORANGE_GYPSUM = registerBlock("orange_gypsum",
            properties -> new Block(properties.mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block ORANGE_GYPSUM_POWDER = registerBlock("orange_gypsum_powder",
            properties -> new GypsumPowderBlock(properties.mapColor(MapColor.COLOR_ORANGE).instrument(NoteBlockInstrument.SNARE).sound(BlockSoundSets.SAND).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block PINK_GYPSUM = registerBlock("pink_gypsum",
            properties -> new Block(properties.mapColor(MapColor.COLOR_PINK).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block PINK_GYPSUM_POWDER = registerBlock("pink_gypsum_powder",
            properties -> new GypsumPowderBlock(properties.mapColor(MapColor.COLOR_PINK).instrument(NoteBlockInstrument.SNARE).sound(BlockSoundSets.SAND).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block PURPLE_GYPSUM = registerBlock("purple_gypsum",
            properties -> new Block(properties.mapColor(MapColor.COLOR_PURPLE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block PURPLE_GYPSUM_POWDER = registerBlock("purple_gypsum_powder",
            properties -> new GypsumPowderBlock(properties.mapColor(MapColor.COLOR_PURPLE).instrument(NoteBlockInstrument.SNARE).sound(BlockSoundSets.SAND).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block RED_GYPSUM = registerBlock("red_gypsum",
            properties -> new Block(properties.mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block RED_GYPSUM_POWDER = registerBlock("red_gypsum_powder",
            properties -> new GypsumPowderBlock(properties.mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.SNARE).sound(BlockSoundSets.SAND).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block WHITE_GYPSUM = registerBlock("white_gypsum",
            properties -> new Block(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block WHITE_GYPSUM_POWDER = registerBlock("white_gypsum_powder",
            properties -> new GypsumPowderBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.SNARE).sound(BlockSoundSets.SAND).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block YELLOW_GYPSUM = registerBlock("yellow_gypsum",
            properties -> new Block(properties.mapColor(MapColor.COLOR_YELLOW).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6)));

    public static final Block YELLOW_GYPSUM_POWDER = registerBlock("yellow_gypsum_powder",
            properties -> new GypsumPowderBlock(properties.mapColor(MapColor.COLOR_YELLOW).instrument(NoteBlockInstrument.SNARE).sound(BlockSoundSets.SAND).requiresCorrectToolForDrops().strength(1.5F, 6)));

    //Adds Ore
    public static final Block PINKU_ORE = registerBlock("pinku_ore",
            properties -> new Block(properties
                    .mapColor(MapColor.SAND).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().sound(BlockSoundSets.NETHERITE_BLOCK).strength(15, 9).lightLevel(s -> 1)));
                        //10 Moh Scale
    public static final Block RAINBOW_PYRITE_ORE = registerBlock("rainbow_pyrite_ore",
            properties -> new DropExperienceBlock(UniformInt.of(3, 7), properties
                    .mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(4, 7)));
                        //6 Moh Scale
    public static final Block SANDSTONE_RAINBOW_PYRITE_ORE = registerBlock("sandstone_rainbow_pyrite_ore",
            properties -> new DropExperienceBlock(UniformInt.of(3, 7), properties
                    .mapColor(MapColor.SAND).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(4.8F, 7.2F)));

    public static final Block BAUXITE_RAINBOW_PYRITE_ORE = registerBlock("bauxite_rainbow_pyrite_ore",
            properties -> new DropExperienceBlock(UniformInt.of(3, 7), properties
                    .mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(4.8F, 7.2F)));

    public static final Block WOLFRAMITE_ORE = registerBlock("wolframite_ore",
            properties -> new DropExperienceBlock(UniformInt.of(2, 5), properties
                    .mapColor(MapColor.DIRT).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3, 4)));
                        //4.5 Moh Scale
    public static final Block NETHERRACK_WOLFRAMITE_ORE = registerBlock("netherrack_wolframite_ore",
            properties -> new DropExperienceBlock(UniformInt.of(2, 5), properties
                    .mapColor(MapColor.DIRT).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3, 4)));

    public static final Block SCHEELITE_ORE = registerBlock("scheelite_ore",
            properties -> new DropExperienceBlock(UniformInt.of(2, 5), properties
                    .mapColor(MapColor.NETHER).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3, 4).sound(BlockSoundSets.NETHERRACK)));
                        //4.5 Moh Scale
    public static final Block DEEPSLATE_SAPPHIRE_ORE = registerBlock("deepslate_sapphire_ore",
            properties -> new DropExperienceBlock(UniformInt.of(5, 8), properties
                    .mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(10, 8).sound(BlockSoundSets.DEEPSLATE)));

    public static final Block SAPPHIRE_ORE = registerBlock("sapphire_ore",
            properties -> new DropExperienceBlock(UniformInt.of(5, 8), properties
                    .mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(9, 7)));
                        //9 Moh Scale
    public static final Block NEPHRITE_ORE = registerBlock("nephrite_ore",
            properties -> new DropExperienceBlock(UniformInt.of(2, 5), properties
                    .mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(4.5F, 6.5F)));
                        //6.5 Moh Scale
    public static final Block JADEITE_ORE = registerBlock("jadeite_ore",
            properties -> new DropExperienceBlock(UniformInt.of(2, 5), properties
                    .mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(5, 7)));
                        //7 Moh Scale
    public static final Block PLATINUM_ORE = registerBlock("platinum_ore",
            properties -> new DropExperienceBlock(UniformInt.of(2, 5), properties
                    .mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3, 4)));
                        //4.5 Moh Scale

    public static final Block NETHERRACK_PLATINUM_ORE = registerBlock("netherrack_platinum_ore",
            properties -> new DropExperienceBlock(UniformInt.of(2, 5), properties
                    .mapColor(MapColor.NETHER).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3, 4)));

    public static final Block DEEPSLATE_PLATINUM_ORE = registerBlock("deepslate_platinum_ore",
            properties -> new DropExperienceBlock(UniformInt.of(2, 5), properties
                    .mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3, 4).sound(BlockSoundSets.DEEPSLATE)));

    public static final Block SUGILITE_ORE = registerBlock("sugilite_ore",
            properties -> new DropExperienceBlock(UniformInt.of(2, 5), properties
                    .mapColor(MapColor.COLOR_PURPLE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(4F, 7F)));
                        //Moh Scale 6
    public static final Block BISMUTH_ORE = registerBlock("bismuth_ore",
            properties -> new DropExperienceBlock(UniformInt.of(2, 5), properties
                    .mapColor(MapColor.COLOR_LIGHT_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2F, 3F)));
                        //Moh Scale 2
    public static final Block GYPSUM_ORE = registerBlock("gypsum_ore",
           properties -> new DropExperienceBlock(UniformInt.of(2, 5), properties
                   .mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2F, 3F)));
                        //Moh Scale 2

    //Stairs
    public static final Block LIMESTONE_STAIRS = registerBlock("limestone_stairs",
            properties -> new StairBlock(ModBlocks.LIMESTONE.defaultBlockState(),properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2, 6)));
    public static final Block POLISHED_LIMESTONE_STAIRS = registerBlock("polished_limestone_stairs",
            properties -> new StairBlock(ModBlocks.POLISHED_LIMESTONE.defaultBlockState(),properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2, 6)));
    public static final Block LIMESTONE_BRICK_STAIRS = registerBlock("limestone_brick_stairs",
            properties -> new StairBlock(ModBlocks.LIMESTONE_BRICKS.defaultBlockState(),properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2, 6)));
    public static final Block SLATE_STAIRS = registerBlock("slate_stairs",
            properties -> new StairBlock(ModBlocks.SLATE.defaultBlockState(),properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2, 6)));
    public static final Block POLISHED_SLATE_STAIRS = registerBlock("polished_slate_stairs",
            properties -> new StairBlock(ModBlocks.POLISHED_SLATE.defaultBlockState(),properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2, 6)));
    public static final Block SLATE_TILE_STAIRS = registerBlock("slate_tile_stairs",
            properties -> new StairBlock(ModBlocks.SLATE_TILES.defaultBlockState(),properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2, 6)));
    public static final Block GYPSUM_STAIRS = registerBlock("gypsum_stairs",
            properties -> new StairBlock(ModBlocks.GYPSUM.defaultBlockState(),properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2, 6)));
    public static final Block POLISHED_GYPSUM_STAIRS = registerBlock("polished_gypsum_stairs",
            properties -> new StairBlock(ModBlocks.POLISHED_GYPSUM.defaultBlockState(),properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2, 6)));
    public static final Block GYPSUM_BRICK_STAIRS = registerBlock("gypsum_brick_stairs",
            properties -> new StairBlock(ModBlocks.GYPSUM_BRICKS.defaultBlockState(),properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2, 6)));

    //Slabs
    public static final Block LIMESTONE_SLAB = registerBlock("limestone_slab",
            properties -> new SlabBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2, 6)));
    public static final Block POLISHED_LIMESTONE_SLAB = registerBlock("polished_limestone_slab",
            properties -> new SlabBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2, 6)));
    public static final Block LIMESTONE_BRICK_SLAB = registerBlock("limestone_brick_slab",
            properties -> new SlabBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2, 6)));
    public static final Block SLATE_SLAB = registerBlock("slate_slab",
            properties -> new SlabBlock(properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2, 6)));
    public static final Block POLISHED_SLATE_SLAB = registerBlock("polished_slate_slab",
            properties -> new SlabBlock(properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2, 6)));
    public static final Block SLATE_TILE_SLAB = registerBlock("slate_tile_slab",
            properties -> new SlabBlock(properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2, 6)));
    public static final Block GYPSUM_SLAB = registerBlock("gypsum_slab",
            properties -> new SlabBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2, 6)));
    public static final Block POLISHED_GYPSUM_SLAB = registerBlock("polished_gypsum_slab",
            properties -> new SlabBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2, 6)));
    public static final Block GYPSUM_BRICK_SLAB = registerBlock("gypsum_brick_slab",
            properties -> new SlabBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2, 6)));

    //Walls
    public static final Block LIMESTONE_WALL = registerBlock("limestone_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2, 6).forceSolidOn()));
    public static final Block POLISHED_LIMESTONE_WALL = registerBlock("polished_limestone_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2, 6).forceSolidOn()));
    public static final Block LIMESTONE_BRICK_WALL = registerBlock("limestone_brick_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2, 6).forceSolidOn()));
    public static final Block SLATE_WALL = registerBlock("slate_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2, 6).forceSolidOn()));
    public static final Block POLISHED_SLATE_WALL = registerBlock("polished_slate_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2, 6).forceSolidOn()));
    public static final Block SLATE_TILE_WALL = registerBlock("slate_tile_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.DEEPSLATE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2, 6).forceSolidOn()));
    public static final Block GYPSUM_WALL = registerBlock("gypsum_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2, 6).forceSolidOn()));
    public static final Block POLISHED_GYPSUM_WALL = registerBlock("polished_gypsum_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2, 6).forceSolidOn()));
    public static final Block GYPSUM_BRICK_WALL = registerBlock("gypsum_brick_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.QUARTZ).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2, 6).forceSolidOn()));

    //Doors
    public static final Block ALUMINUM_DOOR = registerBlock("aluminum_door",
            properties -> new DoorBlock(BlockSetType.IRON, properties.mapColor(MapColor.SNOW).requiresCorrectToolForDrops().strength(5).noOcclusion().pushReaction(PushReaction.POPPED)));
    public static final Block ALUMINUM_TRAPDOOR = registerBlock("aluminum_trapdoor",
            properties -> new TrapDoorBlock(BlockSetType.IRON, properties.mapColor(MapColor.SNOW).requiresCorrectToolForDrops().strength(5).noOcclusion().isValidSpawn((_, _, _, _) -> false)));

    //Glass
    public static final Block ALUMINUM_GLASS = registerBlock("aluminum_glass",
            properties -> new TransparentBlock(properties.instrument(NoteBlockInstrument.HAT).strength(2, 1000).sound(BlockSoundSets.GLASS)
                    .noOcclusion().isValidSpawn((_, _, _, _) -> false).isRedstoneConductor((_, _, _) -> false).isSuffocating((_, _, _) -> false)) {
                @Override
                public @NonNull VoxelShape getVisualShape(@NonNull BlockState state, @NonNull BlockGetter world, @NonNull BlockPos pos, @NonNull CollisionContext context) {
                    return super.getVisualShape(state, world, pos, context);
                }
            });

    public static final Block ALUMINUM_GLASS_PANE = registerBlock("aluminum_glass_pane",
            properties -> new IronBarsBlock(properties.instrument(NoteBlockInstrument.HAT).strength(2, 1000).sound(BlockSoundSets.GLASS).noOcclusion()) {
                @Override
                public @NonNull VoxelShape getVisualShape(@NonNull BlockState state, @NonNull BlockGetter world, @NonNull BlockPos pos, @NonNull CollisionContext context) {
                    return super.getVisualShape(state, world, pos, context);
                }
            });

    //Entity Blocks
    public static final Block CRUSHER = registerBlock("crusher",
            properties -> new CrusherBlock(properties
                    .mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.5F).lightLevel(state -> state.getValue(BlockStateProperties.LIT) ? 13 : 0)));

    public static final Block FOUNDRY = registerBlock("foundry",
            properties -> new FoundryBlock(properties
                    .mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.5F).lightLevel(state -> state.getValue(BlockStateProperties.LIT) ? 13 : 0)));

    public static final Block HYDRO_CRAFTER = registerBlock("hydro_crafter",
            properties -> new HydroCrafterBlock(properties
                    .mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.5F).lightLevel(state -> state.getValue(BlockStateProperties.LIT) ? 13 : 0)
                    .noOcclusion().isValidSpawn((_, _, _, _) -> false).isSuffocating((_, _, _) -> false)) {
                @Override
                public @NonNull VoxelShape getVisualShape(@NonNull BlockState state, @NonNull BlockGetter world, @NonNull BlockPos pos, @NonNull CollisionContext context) {
                return super.getVisualShape(state, world, pos, context);
                }
            });

    public static ResourceKey<Block> create(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Identifier id = Identifier.fromNamespaceAndPath(Houseki.MOD_ID, name);
        Block block = Registry.register(BuiltInRegistries.BLOCK, id,
                function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, id))));
        BLOCK_ITEMS.put(id, block);
        return block;
    }

    public static void registerBlockItems() {
        BLOCK_ITEMS.forEach((id, block) -> {
            BlockItem item = Registry.register(BuiltInRegistries.ITEM, id,
                    new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                            .setId(ResourceKey.create(Registries.ITEM, id))));
            item.registerBlocks(Item.BY_BLOCK, item);
        });
    }

    public static void registerModBlocks() {
        Houseki.LOGGER.info("Registering ModBlocks for " + Houseki.MOD_ID);
    }
}