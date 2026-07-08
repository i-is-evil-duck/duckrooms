package com.j3ly.duckrooms.block;

import com.j3ly.duckrooms.DuckRooms;
import com.j3ly.duckrooms.block.custom.CeilingLightBlock;
import com.j3ly.duckrooms.block.custom.NoClipBlock;
import com.j3ly.duckrooms.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, DuckRooms.MOD_ID);

    // ============ WALLPAPER ============
    public static final RegistryObject<Block> WALLPAPER_WHITE = registerBlock("wallpaper_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> WALLPAPER_BLUE = registerBlock("wallpaper_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> WALLPAPER_YELLOW = registerBlock("wallpaper_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));

    public static final RegistryObject<Block> DIRTY_WALLPAPER_WHITE = registerBlock("dirty_wallpaper_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> DIRTY_WALLPAPER_BLUE = registerBlock("dirty_wallpaper_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> DIRTY_WALLPAPER_YELLOW = registerBlock("dirty_wallpaper_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));

    public static final RegistryObject<Block> BLOODY_WALLPAPER_WHITE = registerBlock("bloody_wallpaper_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> BLOODY_WALLPAPER_BLUE = registerBlock("bloody_wallpaper_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> BLOODY_WALLPAPER_YELLOW = registerBlock("bloody_wallpaper_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));

    public static final RegistryObject<Block> WET_WALLPAPER_WHITE = registerBlock("wet_wallpaper_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> WET_WALLPAPER_BLUE = registerBlock("wet_wallpaper_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> WET_WALLPAPER_YELLOW = registerBlock("wet_wallpaper_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));

    public static final RegistryObject<Block> DAMP_WALLPAPER_WHITE = registerBlock("damp_wallpaper_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> DAMP_WALLPAPER_BLUE = registerBlock("damp_wallpaper_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> DAMP_WALLPAPER_YELLOW = registerBlock("damp_wallpaper_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));

    public static final RegistryObject<Block> TORN_WALLPAPER_WHITE = registerBlock("torn_wallpaper_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL).noOcclusion()));
    public static final RegistryObject<Block> TORN_WALLPAPER_BLUE = registerBlock("torn_wallpaper_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL).noOcclusion()));
    public static final RegistryObject<Block> TORN_WALLPAPER_YELLOW = registerBlock("torn_wallpaper_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL).noOcclusion()));

    public static final RegistryObject<Block> SLIGHTLY_TORN_WALLPAPER_WHITE = registerBlock("slightly_torn_wallpaper_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> SLIGHTLY_TORN_WALLPAPER_BLUE = registerBlock("slightly_torn_wallpaper_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> SLIGHTLY_TORN_WALLPAPER_YELLOW = registerBlock("slightly_torn_wallpaper_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));

    public static final RegistryObject<Block> WEATHERED_WALLPAPER_WHITE = registerBlock("weathered_wallpaper_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> WEATHERED_WALLPAPER_BLUE = registerBlock("weathered_wallpaper_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> WEATHERED_WALLPAPER_YELLOW = registerBlock("weathered_wallpaper_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));

    public static final RegistryObject<Block> SLIGHTLY_WEATHERED_WALLPAPER_WHITE = registerBlock("slightly_weathered_wallpaper_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> SLIGHTLY_WEATHERED_WALLPAPER_BLUE = registerBlock("slightly_weathered_wallpaper_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> SLIGHTLY_WEATHERED_WALLPAPER_YELLOW = registerBlock("slightly_weathered_wallpaper_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));

    // NoClip Wallpaper
    public static final RegistryObject<Block> NOCLIP_WALLPAPER_WHITE = registerBlock("noclip_wallpaper_white",
            () -> new NoClipBlock(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL).noOcclusion().noCollission()));
    public static final RegistryObject<Block> NOCLIP_WALLPAPER_BLUE = registerBlock("noclip_wallpaper_blue",
            () -> new NoClipBlock(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL).noOcclusion().noCollission()));
    public static final RegistryObject<Block> NOCLIP_WALLPAPER_YELLOW = registerBlock("noclip_wallpaper_yellow",
            () -> new NoClipBlock(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL).noOcclusion().noCollission()));

    // ============ CARPET ============
    public static final RegistryObject<Block> CARPET_WHITE = registerBlock("carpet_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> CARPET_BLUE = registerBlock("carpet_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> CARPET_YELLOW = registerBlock("carpet_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));

    public static final RegistryObject<Block> DIRTY_CARPET_WHITE = registerBlock("dirty_carpet_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> DIRTY_CARPET_BLUE = registerBlock("dirty_carpet_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> DIRTY_CARPET_YELLOW = registerBlock("dirty_carpet_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));

    public static final RegistryObject<Block> BLOODY_CARPET_WHITE = registerBlock("bloody_carpet_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> BLOODY_CARPET_BLUE = registerBlock("bloody_carpet_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> BLOODY_CARPET_YELLOW = registerBlock("bloody_carpet_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));

    public static final RegistryObject<Block> WET_CARPET_WHITE = registerBlock("wet_carpet_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> WET_CARPET_BLUE = registerBlock("wet_carpet_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> WET_CARPET_YELLOW = registerBlock("wet_carpet_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));

    public static final RegistryObject<Block> DAMP_CARPET_WHITE = registerBlock("damp_carpet_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> DAMP_CARPET_BLUE = registerBlock("damp_carpet_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> DAMP_CARPET_YELLOW = registerBlock("damp_carpet_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));

    public static final RegistryObject<Block> TORN_CARPET_WHITE = registerBlock("torn_carpet_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL).noOcclusion()));
    public static final RegistryObject<Block> TORN_CARPET_BLUE = registerBlock("torn_carpet_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL).noOcclusion()));
    public static final RegistryObject<Block> TORN_CARPET_YELLOW = registerBlock("torn_carpet_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL).noOcclusion()));

    public static final RegistryObject<Block> SLIGHTLY_TORN_CARPET_WHITE = registerBlock("slightly_torn_carpet_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> SLIGHTLY_TORN_CARPET_BLUE = registerBlock("slightly_torn_carpet_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> SLIGHTLY_TORN_CARPET_YELLOW = registerBlock("slightly_torn_carpet_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));

    public static final RegistryObject<Block> WEATHERED_CARPET_WHITE = registerBlock("weathered_carpet_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> WEATHERED_CARPET_BLUE = registerBlock("weathered_carpet_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> WEATHERED_CARPET_YELLOW = registerBlock("weathered_carpet_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));

    public static final RegistryObject<Block> SLIGHTLY_WEATHERED_CARPET_WHITE = registerBlock("slightly_weathered_carpet_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> SLIGHTLY_WEATHERED_CARPET_BLUE = registerBlock("slightly_weathered_carpet_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> SLIGHTLY_WEATHERED_CARPET_YELLOW = registerBlock("slightly_weathered_carpet_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));

    // NoClip Carpet
    public static final RegistryObject<Block> NOCLIP_CARPET_WHITE = registerBlock("noclip_carpet_white",
            () -> new NoClipBlock(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL).noOcclusion().noCollission()));
    public static final RegistryObject<Block> NOCLIP_CARPET_BLUE = registerBlock("noclip_carpet_blue",
            () -> new NoClipBlock(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL).noOcclusion().noCollission()));
    public static final RegistryObject<Block> NOCLIP_CARPET_YELLOW = registerBlock("noclip_carpet_yellow",
            () -> new NoClipBlock(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL).noOcclusion().noCollission()));

    // ============ CARPET STAIRS ============
    public static final RegistryObject<Block> CARPET_STAIRS_WHITE = registerBlock("carpet_stairs_white",
            () -> new StairBlock(() -> CARPET_WHITE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> CARPET_STAIRS_BLUE = registerBlock("carpet_stairs_blue",
            () -> new StairBlock(() -> CARPET_BLUE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> CARPET_STAIRS_YELLOW = registerBlock("carpet_stairs_yellow",
            () -> new StairBlock(() -> CARPET_YELLOW.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));

    public static final RegistryObject<Block> DIRTY_CARPET_STAIRS_WHITE = registerBlock("dirty_carpet_stairs_white",
            () -> new StairBlock(() -> DIRTY_CARPET_WHITE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> DIRTY_CARPET_STAIRS_BLUE = registerBlock("dirty_carpet_stairs_blue",
            () -> new StairBlock(() -> DIRTY_CARPET_BLUE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> DIRTY_CARPET_STAIRS_YELLOW = registerBlock("dirty_carpet_stairs_yellow",
            () -> new StairBlock(() -> DIRTY_CARPET_YELLOW.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));

    public static final RegistryObject<Block> BLOODY_CARPET_STAIRS_WHITE = registerBlock("bloody_carpet_stairs_white",
            () -> new StairBlock(() -> BLOODY_CARPET_WHITE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> BLOODY_CARPET_STAIRS_BLUE = registerBlock("bloody_carpet_stairs_blue",
            () -> new StairBlock(() -> BLOODY_CARPET_BLUE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> BLOODY_CARPET_STAIRS_YELLOW = registerBlock("bloody_carpet_stairs_yellow",
            () -> new StairBlock(() -> BLOODY_CARPET_YELLOW.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));

    public static final RegistryObject<Block> WET_CARPET_STAIRS_WHITE = registerBlock("wet_carpet_stairs_white",
            () -> new StairBlock(() -> WET_CARPET_WHITE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> WET_CARPET_STAIRS_BLUE = registerBlock("wet_carpet_stairs_blue",
            () -> new StairBlock(() -> WET_CARPET_BLUE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> WET_CARPET_STAIRS_YELLOW = registerBlock("wet_carpet_stairs_yellow",
            () -> new StairBlock(() -> WET_CARPET_YELLOW.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));

    public static final RegistryObject<Block> DAMP_CARPET_STAIRS_WHITE = registerBlock("damp_carpet_stairs_white",
            () -> new StairBlock(() -> DAMP_CARPET_WHITE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> DAMP_CARPET_STAIRS_BLUE = registerBlock("damp_carpet_stairs_blue",
            () -> new StairBlock(() -> DAMP_CARPET_BLUE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> DAMP_CARPET_STAIRS_YELLOW = registerBlock("damp_carpet_stairs_yellow",
            () -> new StairBlock(() -> DAMP_CARPET_YELLOW.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));

    public static final RegistryObject<Block> TORN_CARPET_STAIRS_WHITE = registerBlock("torn_carpet_stairs_white",
            () -> new StairBlock(() -> TORN_CARPET_WHITE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL).noOcclusion()));
    public static final RegistryObject<Block> TORN_CARPET_STAIRS_BLUE = registerBlock("torn_carpet_stairs_blue",
            () -> new StairBlock(() -> TORN_CARPET_BLUE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL).noOcclusion()));
    public static final RegistryObject<Block> TORN_CARPET_STAIRS_YELLOW = registerBlock("torn_carpet_stairs_yellow",
            () -> new StairBlock(() -> TORN_CARPET_YELLOW.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL).noOcclusion()));

    public static final RegistryObject<Block> SLIGHTLY_TORN_CARPET_STAIRS_WHITE = registerBlock("slightly_torn_carpet_stairs_white",
            () -> new StairBlock(() -> SLIGHTLY_TORN_CARPET_WHITE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> SLIGHTLY_TORN_CARPET_STAIRS_BLUE = registerBlock("slightly_torn_carpet_stairs_blue",
            () -> new StairBlock(() -> SLIGHTLY_TORN_CARPET_BLUE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> SLIGHTLY_TORN_CARPET_STAIRS_YELLOW = registerBlock("slightly_torn_carpet_stairs_yellow",
            () -> new StairBlock(() -> SLIGHTLY_TORN_CARPET_YELLOW.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));

    public static final RegistryObject<Block> WEATHERED_CARPET_STAIRS_WHITE = registerBlock("weathered_carpet_stairs_white",
            () -> new StairBlock(() -> WEATHERED_CARPET_WHITE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> WEATHERED_CARPET_STAIRS_BLUE = registerBlock("weathered_carpet_stairs_blue",
            () -> new StairBlock(() -> WEATHERED_CARPET_BLUE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> WEATHERED_CARPET_STAIRS_YELLOW = registerBlock("weathered_carpet_stairs_yellow",
            () -> new StairBlock(() -> WEATHERED_CARPET_YELLOW.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));

    public static final RegistryObject<Block> SLIGHTLY_WEATHERED_CARPET_STAIRS_WHITE = registerBlock("slightly_weathered_carpet_stairs_white",
            () -> new StairBlock(() -> SLIGHTLY_WEATHERED_CARPET_WHITE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> SLIGHTLY_WEATHERED_CARPET_STAIRS_BLUE = registerBlock("slightly_weathered_carpet_stairs_blue",
            () -> new StairBlock(() -> SLIGHTLY_WEATHERED_CARPET_BLUE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> SLIGHTLY_WEATHERED_CARPET_STAIRS_YELLOW = registerBlock("slightly_weathered_carpet_stairs_yellow",
            () -> new StairBlock(() -> SLIGHTLY_WEATHERED_CARPET_YELLOW.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));

    // ============ ROOF TILES ============
    public static final RegistryObject<Block> ROOF_TILE_WHITE = registerBlock("roof_tile_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> ROOF_TILE_BLUE = registerBlock("roof_tile_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> ROOF_TILE_YELLOW = registerBlock("roof_tile_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> DIRTY_ROOF_TILE_WHITE = registerBlock("dirty_roof_tile_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> DIRTY_ROOF_TILE_BLUE = registerBlock("dirty_roof_tile_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> DIRTY_ROOF_TILE_YELLOW = registerBlock("dirty_roof_tile_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> BLOODY_ROOF_TILE_WHITE = registerBlock("bloody_roof_tile_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BLOODY_ROOF_TILE_BLUE = registerBlock("bloody_roof_tile_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BLOODY_ROOF_TILE_YELLOW = registerBlock("bloody_roof_tile_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> WET_ROOF_TILE_WHITE = registerBlock("wet_roof_tile_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> WET_ROOF_TILE_BLUE = registerBlock("wet_roof_tile_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> WET_ROOF_TILE_YELLOW = registerBlock("wet_roof_tile_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> DAMP_ROOF_TILE_WHITE = registerBlock("damp_roof_tile_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> DAMP_ROOF_TILE_BLUE = registerBlock("damp_roof_tile_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> DAMP_ROOF_TILE_YELLOW = registerBlock("damp_roof_tile_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> TORN_ROOF_TILE_WHITE = registerBlock("torn_roof_tile_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops().noOcclusion()));
    public static final RegistryObject<Block> TORN_ROOF_TILE_BLUE = registerBlock("torn_roof_tile_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops().noOcclusion()));
    public static final RegistryObject<Block> TORN_ROOF_TILE_YELLOW = registerBlock("torn_roof_tile_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops().noOcclusion()));

    public static final RegistryObject<Block> SLIGHTLY_TORN_ROOF_TILE_WHITE = registerBlock("slightly_torn_roof_tile_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> SLIGHTLY_TORN_ROOF_TILE_BLUE = registerBlock("slightly_torn_roof_tile_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> SLIGHTLY_TORN_ROOF_TILE_YELLOW = registerBlock("slightly_torn_roof_tile_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> WEATHERED_ROOF_TILE_WHITE = registerBlock("weathered_roof_tile_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> WEATHERED_ROOF_TILE_BLUE = registerBlock("weathered_roof_tile_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> WEATHERED_ROOF_TILE_YELLOW = registerBlock("weathered_roof_tile_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> SLIGHTLY_WEATHERED_ROOF_TILE_WHITE = registerBlock("slightly_weathered_roof_tile_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> SLIGHTLY_WEATHERED_ROOF_TILE_BLUE = registerBlock("slightly_weathered_roof_tile_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> SLIGHTLY_WEATHERED_ROOF_TILE_YELLOW = registerBlock("slightly_weathered_roof_tile_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> MISSING_ROOF_TILE_WHITE = registerBlock("missing_roof_tile_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops().noOcclusion().noCollission()));
    public static final RegistryObject<Block> MISSING_ROOF_TILE_BLUE = registerBlock("missing_roof_tile_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops().noOcclusion().noCollission()));
    public static final RegistryObject<Block> MISSING_ROOF_TILE_YELLOW = registerBlock("missing_roof_tile_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops().noOcclusion().noCollission()));

    // NoClip Roof Tile
    public static final RegistryObject<Block> NOCLIP_ROOF_TILE_WHITE = registerBlock("noclip_roof_tile_white",
            () -> new NoClipBlock(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops().noOcclusion().noCollission()));
    public static final RegistryObject<Block> NOCLIP_ROOF_TILE_BLUE = registerBlock("noclip_roof_tile_blue",
            () -> new NoClipBlock(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops().noOcclusion().noCollission()));
    public static final RegistryObject<Block> NOCLIP_ROOF_TILE_YELLOW = registerBlock("noclip_roof_tile_yellow",
            () -> new NoClipBlock(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops().noOcclusion().noCollission()));

    // ============ ROOF TILE STAIRS ============
    public static final RegistryObject<Block> ROOF_TILE_STAIRS_WHITE = registerBlock("roof_tile_stairs_white",
            () -> new StairBlock(() -> ROOF_TILE_WHITE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> ROOF_TILE_STAIRS_BLUE = registerBlock("roof_tile_stairs_blue",
            () -> new StairBlock(() -> ROOF_TILE_BLUE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> ROOF_TILE_STAIRS_YELLOW = registerBlock("roof_tile_stairs_yellow",
            () -> new StairBlock(() -> ROOF_TILE_YELLOW.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> DIRTY_ROOF_TILE_STAIRS_WHITE = registerBlock("dirty_roof_tile_stairs_white",
            () -> new StairBlock(() -> DIRTY_ROOF_TILE_WHITE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> DIRTY_ROOF_TILE_STAIRS_BLUE = registerBlock("dirty_roof_tile_stairs_blue",
            () -> new StairBlock(() -> DIRTY_ROOF_TILE_BLUE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> DIRTY_ROOF_TILE_STAIRS_YELLOW = registerBlock("dirty_roof_tile_stairs_yellow",
            () -> new StairBlock(() -> DIRTY_ROOF_TILE_YELLOW.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> BLOODY_ROOF_TILE_STAIRS_WHITE = registerBlock("bloody_roof_tile_stairs_white",
            () -> new StairBlock(() -> BLOODY_ROOF_TILE_WHITE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BLOODY_ROOF_TILE_STAIRS_BLUE = registerBlock("bloody_roof_tile_stairs_blue",
            () -> new StairBlock(() -> BLOODY_ROOF_TILE_BLUE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BLOODY_ROOF_TILE_STAIRS_YELLOW = registerBlock("bloody_roof_tile_stairs_yellow",
            () -> new StairBlock(() -> BLOODY_ROOF_TILE_YELLOW.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> WET_ROOF_TILE_STAIRS_WHITE = registerBlock("wet_roof_tile_stairs_white",
            () -> new StairBlock(() -> WET_ROOF_TILE_WHITE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> WET_ROOF_TILE_STAIRS_BLUE = registerBlock("wet_roof_tile_stairs_blue",
            () -> new StairBlock(() -> WET_ROOF_TILE_BLUE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> WET_ROOF_TILE_STAIRS_YELLOW = registerBlock("wet_roof_tile_stairs_yellow",
            () -> new StairBlock(() -> WET_ROOF_TILE_YELLOW.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> DAMP_ROOF_TILE_STAIRS_WHITE = registerBlock("damp_roof_tile_stairs_white",
            () -> new StairBlock(() -> DAMP_ROOF_TILE_WHITE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> DAMP_ROOF_TILE_STAIRS_BLUE = registerBlock("damp_roof_tile_stairs_blue",
            () -> new StairBlock(() -> DAMP_ROOF_TILE_BLUE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> DAMP_ROOF_TILE_STAIRS_YELLOW = registerBlock("damp_roof_tile_stairs_yellow",
            () -> new StairBlock(() -> DAMP_ROOF_TILE_YELLOW.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> TORN_ROOF_TILE_STAIRS_WHITE = registerBlock("torn_roof_tile_stairs_white",
            () -> new StairBlock(() -> TORN_ROOF_TILE_WHITE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops().noOcclusion()));
    public static final RegistryObject<Block> TORN_ROOF_TILE_STAIRS_BLUE = registerBlock("torn_roof_tile_stairs_blue",
            () -> new StairBlock(() -> TORN_ROOF_TILE_BLUE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops().noOcclusion()));
    public static final RegistryObject<Block> TORN_ROOF_TILE_STAIRS_YELLOW = registerBlock("torn_roof_tile_stairs_yellow",
            () -> new StairBlock(() -> TORN_ROOF_TILE_YELLOW.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops().noOcclusion()));

    public static final RegistryObject<Block> SLIGHTLY_TORN_ROOF_TILE_STAIRS_WHITE = registerBlock("slightly_torn_roof_tile_stairs_white",
            () -> new StairBlock(() -> SLIGHTLY_TORN_ROOF_TILE_WHITE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> SLIGHTLY_TORN_ROOF_TILE_STAIRS_BLUE = registerBlock("slightly_torn_roof_tile_stairs_blue",
            () -> new StairBlock(() -> SLIGHTLY_TORN_ROOF_TILE_BLUE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> SLIGHTLY_TORN_ROOF_TILE_STAIRS_YELLOW = registerBlock("slightly_torn_roof_tile_stairs_yellow",
            () -> new StairBlock(() -> SLIGHTLY_TORN_ROOF_TILE_YELLOW.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> WEATHERED_ROOF_TILE_STAIRS_WHITE = registerBlock("weathered_roof_tile_stairs_white",
            () -> new StairBlock(() -> WEATHERED_ROOF_TILE_WHITE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> WEATHERED_ROOF_TILE_STAIRS_BLUE = registerBlock("weathered_roof_tile_stairs_blue",
            () -> new StairBlock(() -> WEATHERED_ROOF_TILE_BLUE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> WEATHERED_ROOF_TILE_STAIRS_YELLOW = registerBlock("weathered_roof_tile_stairs_yellow",
            () -> new StairBlock(() -> WEATHERED_ROOF_TILE_YELLOW.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> SLIGHTLY_WEATHERED_ROOF_TILE_STAIRS_WHITE = registerBlock("slightly_weathered_roof_tile_stairs_white",
            () -> new StairBlock(() -> SLIGHTLY_WEATHERED_ROOF_TILE_WHITE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> SLIGHTLY_WEATHERED_ROOF_TILE_STAIRS_BLUE = registerBlock("slightly_weathered_roof_tile_stairs_blue",
            () -> new StairBlock(() -> SLIGHTLY_WEATHERED_ROOF_TILE_BLUE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> SLIGHTLY_WEATHERED_ROOF_TILE_STAIRS_YELLOW = registerBlock("slightly_weathered_roof_tile_stairs_yellow",
            () -> new StairBlock(() -> SLIGHTLY_WEATHERED_ROOF_TILE_YELLOW.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> MISSING_ROOF_TILE_STAIRS_WHITE = registerBlock("missing_roof_tile_stairs_white",
            () -> new StairBlock(() -> MISSING_ROOF_TILE_WHITE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops().noOcclusion().noCollission()));
    public static final RegistryObject<Block> MISSING_ROOF_TILE_STAIRS_BLUE = registerBlock("missing_roof_tile_stairs_blue",
            () -> new StairBlock(() -> MISSING_ROOF_TILE_BLUE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops().noOcclusion().noCollission()));
    public static final RegistryObject<Block> MISSING_ROOF_TILE_STAIRS_YELLOW = registerBlock("missing_roof_tile_stairs_yellow",
            () -> new StairBlock(() -> MISSING_ROOF_TILE_YELLOW.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops().noOcclusion().noCollission()));

    // ============ CEILING LIGHT ============
    public static final RegistryObject<Block> CEILING_LIGHT_WHITE = registerBlock("ceiling_light_white",
            () -> new CeilingLightBlock(BlockBehaviour.Properties.copy(Blocks.GLASS).lightLevel(state -> 15).sound(SoundType.GLASS)));
    public static final RegistryObject<Block> CEILING_LIGHT_BLUE = registerBlock("ceiling_light_blue",
            () -> new CeilingLightBlock(BlockBehaviour.Properties.copy(Blocks.GLASS).lightLevel(state -> 15).sound(SoundType.GLASS)));
    public static final RegistryObject<Block> CEILING_LIGHT_YELLOW = registerBlock("ceiling_light_yellow",
            () -> new CeilingLightBlock(BlockBehaviour.Properties.copy(Blocks.GLASS).lightLevel(state -> 15).sound(SoundType.GLASS)));

    // ============ BASEBOARD ============
    public static final RegistryObject<Block> BASEBOARD_WHITE = registerBlock("baseboard_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).sound(SoundType.WOOD)));
    public static final RegistryObject<Block> BASEBOARD_BLUE = registerBlock("baseboard_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).sound(SoundType.WOOD)));
    public static final RegistryObject<Block> BASEBOARD_YELLOW = registerBlock("baseboard_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).sound(SoundType.WOOD)));

    // ============ POOL TILES ============
    public static final RegistryObject<Block> POOL_TILE_WHITE = registerBlock("pool_tile_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> POOL_TILE_BLUE = registerBlock("pool_tile_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> POOL_TILE_YELLOW = registerBlock("pool_tile_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> SLIGHTLY_DIRTY_POOL_TILE_WHITE = registerBlock("slightly_dirty_pool_tile_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> SLIGHTLY_DIRTY_POOL_TILE_BLUE = registerBlock("slightly_dirty_pool_tile_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> SLIGHTLY_DIRTY_POOL_TILE_YELLOW = registerBlock("slightly_dirty_pool_tile_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> DIRTY_POOL_TILE_WHITE = registerBlock("dirty_pool_tile_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> DIRTY_POOL_TILE_BLUE = registerBlock("dirty_pool_tile_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> DIRTY_POOL_TILE_YELLOW = registerBlock("dirty_pool_tile_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    // ============ POOL TILE STAIRS ============
    public static final RegistryObject<Block> POOL_TILE_STAIRS_WHITE = registerBlock("pool_tile_stairs_white",
            () -> new StairBlock(() -> POOL_TILE_WHITE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> POOL_TILE_STAIRS_BLUE = registerBlock("pool_tile_stairs_blue",
            () -> new StairBlock(() -> POOL_TILE_BLUE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> POOL_TILE_STAIRS_YELLOW = registerBlock("pool_tile_stairs_yellow",
            () -> new StairBlock(() -> POOL_TILE_YELLOW.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> SLIGHTLY_DIRTY_POOL_TILE_STAIRS_WHITE = registerBlock("slightly_dirty_pool_tile_stairs_white",
            () -> new StairBlock(() -> SLIGHTLY_DIRTY_POOL_TILE_WHITE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> SLIGHTLY_DIRTY_POOL_TILE_STAIRS_BLUE = registerBlock("slightly_dirty_pool_tile_stairs_blue",
            () -> new StairBlock(() -> SLIGHTLY_DIRTY_POOL_TILE_BLUE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> SLIGHTLY_DIRTY_POOL_TILE_STAIRS_YELLOW = registerBlock("slightly_dirty_pool_tile_stairs_yellow",
            () -> new StairBlock(() -> SLIGHTLY_DIRTY_POOL_TILE_YELLOW.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> DIRTY_POOL_TILE_STAIRS_WHITE = registerBlock("dirty_pool_tile_stairs_white",
            () -> new StairBlock(() -> DIRTY_POOL_TILE_WHITE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> DIRTY_POOL_TILE_STAIRS_BLUE = registerBlock("dirty_pool_tile_stairs_blue",
            () -> new StairBlock(() -> DIRTY_POOL_TILE_BLUE.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> DIRTY_POOL_TILE_STAIRS_YELLOW = registerBlock("dirty_pool_tile_stairs_yellow",
            () -> new StairBlock(() -> DIRTY_POOL_TILE_YELLOW.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).sound(SoundType.STONE).requiresCorrectToolForDrops()));


    // ============ EXHAUST FAN ============
    public static final RegistryObject<Block> EXHAUST_FAN = registerBlock("exhaust_fan",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).sound(SoundType.METAL).requiresCorrectToolForDrops()));

    // ============ GRUNGE BLOCKS (textured vines, not climbable) ============
    public static final RegistryObject<Block> GRUNGE_A = registerBlock("grunge_a",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.VINE).sound(SoundType.VINE).noCollission().noOcclusion()));
    public static final RegistryObject<Block> GRUNGE_B = registerBlock("grunge_b",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.VINE).sound(SoundType.VINE).noCollission().noOcclusion()));
    public static final RegistryObject<Block> GRUNGE_C = registerBlock("grunge_c",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.VINE).sound(SoundType.VINE).noCollission().noOcclusion()));
    public static final RegistryObject<Block> GRUNGE_D = registerBlock("grunge_d",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.VINE).sound(SoundType.VINE).noCollission().noOcclusion()));
    public static final RegistryObject<Block> GRUNGE_E = registerBlock("grunge_e",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.VINE).sound(SoundType.VINE).noCollission().noOcclusion()));

    // ============ WALLPAPER WITH MOULDING ============
    public static final RegistryObject<Block> WALLPAPER_WITH_MOULDING_WHITE = registerBlock("wallpaper_with_moulding_white",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> WALLPAPER_WITH_MOULDING_BLUE = registerBlock("wallpaper_with_moulding_blue",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));
    public static final RegistryObject<Block> WALLPAPER_WITH_MOULDING_YELLOW = registerBlock("wallpaper_with_moulding_yellow",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).sound(SoundType.WOOL)));

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block) {
        return ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
