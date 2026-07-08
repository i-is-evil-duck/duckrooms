package com.j3ly.duckrooms.item;

import com.j3ly.duckrooms.DuckRooms;
import com.j3ly.duckrooms.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, DuckRooms.MOD_ID);

    public static final RegistryObject<CreativeModeTab> DUCKROOMS_TAB = CREATIVE_MODE_TABS.register("duckrooms_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModBlocks.WALLPAPER_WHITE.get()))
                    .title(Component.translatable("creativetab.duckrooms.duckrooms_tab"))
                    .displayItems((pParameters, pOutput) -> {
                        // Wallpaper
                        pOutput.accept(ModBlocks.WALLPAPER_WHITE.get());
                        pOutput.accept(ModBlocks.WALLPAPER_BLUE.get());
                        pOutput.accept(ModBlocks.WALLPAPER_YELLOW.get());
                        pOutput.accept(ModBlocks.DIRTY_WALLPAPER_WHITE.get());
                        pOutput.accept(ModBlocks.DIRTY_WALLPAPER_BLUE.get());
                        pOutput.accept(ModBlocks.DIRTY_WALLPAPER_YELLOW.get());
                        pOutput.accept(ModBlocks.BLOODY_WALLPAPER_WHITE.get());
                        pOutput.accept(ModBlocks.BLOODY_WALLPAPER_BLUE.get());
                        pOutput.accept(ModBlocks.BLOODY_WALLPAPER_YELLOW.get());
                        pOutput.accept(ModBlocks.WET_WALLPAPER_WHITE.get());
                        pOutput.accept(ModBlocks.WET_WALLPAPER_BLUE.get());
                        pOutput.accept(ModBlocks.WET_WALLPAPER_YELLOW.get());
                        pOutput.accept(ModBlocks.DAMP_WALLPAPER_WHITE.get());
                        pOutput.accept(ModBlocks.DAMP_WALLPAPER_BLUE.get());
                        pOutput.accept(ModBlocks.DAMP_WALLPAPER_YELLOW.get());
                        pOutput.accept(ModBlocks.TORN_WALLPAPER_WHITE.get());
                        pOutput.accept(ModBlocks.TORN_WALLPAPER_BLUE.get());
                        pOutput.accept(ModBlocks.TORN_WALLPAPER_YELLOW.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_TORN_WALLPAPER_WHITE.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_TORN_WALLPAPER_BLUE.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_TORN_WALLPAPER_YELLOW.get());
                        pOutput.accept(ModBlocks.WEATHERED_WALLPAPER_WHITE.get());
                        pOutput.accept(ModBlocks.WEATHERED_WALLPAPER_BLUE.get());
                        pOutput.accept(ModBlocks.WEATHERED_WALLPAPER_YELLOW.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_WEATHERED_WALLPAPER_WHITE.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_WEATHERED_WALLPAPER_BLUE.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_WEATHERED_WALLPAPER_YELLOW.get());
                        // Wallpaper with Moulding
                        pOutput.accept(ModBlocks.WALLPAPER_WITH_MOULDING_WHITE.get());
                        pOutput.accept(ModBlocks.WALLPAPER_WITH_MOULDING_BLUE.get());
                        pOutput.accept(ModBlocks.WALLPAPER_WITH_MOULDING_YELLOW.get());
                        // NoClip Wallpaper
                        pOutput.accept(ModBlocks.NOCLIP_WALLPAPER_WHITE.get());
                        pOutput.accept(ModBlocks.NOCLIP_WALLPAPER_BLUE.get());
                        pOutput.accept(ModBlocks.NOCLIP_WALLPAPER_YELLOW.get());
                        // Carpet
                        pOutput.accept(ModBlocks.CARPET_WHITE.get());
                        pOutput.accept(ModBlocks.CARPET_BLUE.get());
                        pOutput.accept(ModBlocks.CARPET_YELLOW.get());
                        pOutput.accept(ModBlocks.DIRTY_CARPET_WHITE.get());
                        pOutput.accept(ModBlocks.DIRTY_CARPET_BLUE.get());
                        pOutput.accept(ModBlocks.DIRTY_CARPET_YELLOW.get());
                        pOutput.accept(ModBlocks.BLOODY_CARPET_WHITE.get());
                        pOutput.accept(ModBlocks.BLOODY_CARPET_BLUE.get());
                        pOutput.accept(ModBlocks.BLOODY_CARPET_YELLOW.get());
                        pOutput.accept(ModBlocks.WET_CARPET_WHITE.get());
                        pOutput.accept(ModBlocks.WET_CARPET_BLUE.get());
                        pOutput.accept(ModBlocks.WET_CARPET_YELLOW.get());
                        pOutput.accept(ModBlocks.DAMP_CARPET_WHITE.get());
                        pOutput.accept(ModBlocks.DAMP_CARPET_BLUE.get());
                        pOutput.accept(ModBlocks.DAMP_CARPET_YELLOW.get());
                        pOutput.accept(ModBlocks.TORN_CARPET_WHITE.get());
                        pOutput.accept(ModBlocks.TORN_CARPET_BLUE.get());
                        pOutput.accept(ModBlocks.TORN_CARPET_YELLOW.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_TORN_CARPET_WHITE.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_TORN_CARPET_BLUE.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_TORN_CARPET_YELLOW.get());
                        pOutput.accept(ModBlocks.WEATHERED_CARPET_WHITE.get());
                        pOutput.accept(ModBlocks.WEATHERED_CARPET_BLUE.get());
                        pOutput.accept(ModBlocks.WEATHERED_CARPET_YELLOW.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_WEATHERED_CARPET_WHITE.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_WEATHERED_CARPET_BLUE.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_WEATHERED_CARPET_YELLOW.get());
                        // Carpet Stairs
                        pOutput.accept(ModBlocks.CARPET_STAIRS_WHITE.get());
                        pOutput.accept(ModBlocks.CARPET_STAIRS_BLUE.get());
                        pOutput.accept(ModBlocks.CARPET_STAIRS_YELLOW.get());
                        pOutput.accept(ModBlocks.DIRTY_CARPET_STAIRS_WHITE.get());
                        pOutput.accept(ModBlocks.DIRTY_CARPET_STAIRS_BLUE.get());
                        pOutput.accept(ModBlocks.DIRTY_CARPET_STAIRS_YELLOW.get());
                        pOutput.accept(ModBlocks.BLOODY_CARPET_STAIRS_WHITE.get());
                        pOutput.accept(ModBlocks.BLOODY_CARPET_STAIRS_BLUE.get());
                        pOutput.accept(ModBlocks.BLOODY_CARPET_STAIRS_YELLOW.get());
                        pOutput.accept(ModBlocks.WET_CARPET_STAIRS_WHITE.get());
                        pOutput.accept(ModBlocks.WET_CARPET_STAIRS_BLUE.get());
                        pOutput.accept(ModBlocks.WET_CARPET_STAIRS_YELLOW.get());
                        pOutput.accept(ModBlocks.DAMP_CARPET_STAIRS_WHITE.get());
                        pOutput.accept(ModBlocks.DAMP_CARPET_STAIRS_BLUE.get());
                        pOutput.accept(ModBlocks.DAMP_CARPET_STAIRS_YELLOW.get());
                        pOutput.accept(ModBlocks.TORN_CARPET_STAIRS_WHITE.get());
                        pOutput.accept(ModBlocks.TORN_CARPET_STAIRS_BLUE.get());
                        pOutput.accept(ModBlocks.TORN_CARPET_STAIRS_YELLOW.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_TORN_CARPET_STAIRS_WHITE.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_TORN_CARPET_STAIRS_BLUE.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_TORN_CARPET_STAIRS_YELLOW.get());
                        pOutput.accept(ModBlocks.WEATHERED_CARPET_STAIRS_WHITE.get());
                        pOutput.accept(ModBlocks.WEATHERED_CARPET_STAIRS_BLUE.get());
                        pOutput.accept(ModBlocks.WEATHERED_CARPET_STAIRS_YELLOW.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_WEATHERED_CARPET_STAIRS_WHITE.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_WEATHERED_CARPET_STAIRS_BLUE.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_WEATHERED_CARPET_STAIRS_YELLOW.get());
                        // NoClip Carpet
                        pOutput.accept(ModBlocks.NOCLIP_CARPET_WHITE.get());
                        pOutput.accept(ModBlocks.NOCLIP_CARPET_BLUE.get());
                        pOutput.accept(ModBlocks.NOCLIP_CARPET_YELLOW.get());
                        // Roof Tiles
                        pOutput.accept(ModBlocks.ROOF_TILE_WHITE.get());
                        pOutput.accept(ModBlocks.ROOF_TILE_BLUE.get());
                        pOutput.accept(ModBlocks.ROOF_TILE_YELLOW.get());
                        pOutput.accept(ModBlocks.DIRTY_ROOF_TILE_WHITE.get());
                        pOutput.accept(ModBlocks.DIRTY_ROOF_TILE_BLUE.get());
                        pOutput.accept(ModBlocks.DIRTY_ROOF_TILE_YELLOW.get());
                        pOutput.accept(ModBlocks.BLOODY_ROOF_TILE_WHITE.get());
                        pOutput.accept(ModBlocks.BLOODY_ROOF_TILE_BLUE.get());
                        pOutput.accept(ModBlocks.BLOODY_ROOF_TILE_YELLOW.get());
                        pOutput.accept(ModBlocks.WET_ROOF_TILE_WHITE.get());
                        pOutput.accept(ModBlocks.WET_ROOF_TILE_BLUE.get());
                        pOutput.accept(ModBlocks.WET_ROOF_TILE_YELLOW.get());
                        pOutput.accept(ModBlocks.DAMP_ROOF_TILE_WHITE.get());
                        pOutput.accept(ModBlocks.DAMP_ROOF_TILE_BLUE.get());
                        pOutput.accept(ModBlocks.DAMP_ROOF_TILE_YELLOW.get());
                        pOutput.accept(ModBlocks.TORN_ROOF_TILE_WHITE.get());
                        pOutput.accept(ModBlocks.TORN_ROOF_TILE_BLUE.get());
                        pOutput.accept(ModBlocks.TORN_ROOF_TILE_YELLOW.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_TORN_ROOF_TILE_WHITE.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_TORN_ROOF_TILE_BLUE.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_TORN_ROOF_TILE_YELLOW.get());
                        pOutput.accept(ModBlocks.WEATHERED_ROOF_TILE_WHITE.get());
                        pOutput.accept(ModBlocks.WEATHERED_ROOF_TILE_BLUE.get());
                        pOutput.accept(ModBlocks.WEATHERED_ROOF_TILE_YELLOW.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_WEATHERED_ROOF_TILE_WHITE.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_WEATHERED_ROOF_TILE_BLUE.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_WEATHERED_ROOF_TILE_YELLOW.get());
                        pOutput.accept(ModBlocks.MISSING_ROOF_TILE_WHITE.get());
                        pOutput.accept(ModBlocks.MISSING_ROOF_TILE_BLUE.get());
                        pOutput.accept(ModBlocks.MISSING_ROOF_TILE_YELLOW.get());
                        // Roof Tile Stairs
                        pOutput.accept(ModBlocks.ROOF_TILE_STAIRS_WHITE.get());
                        pOutput.accept(ModBlocks.ROOF_TILE_STAIRS_BLUE.get());
                        pOutput.accept(ModBlocks.ROOF_TILE_STAIRS_YELLOW.get());
                        pOutput.accept(ModBlocks.DIRTY_ROOF_TILE_STAIRS_WHITE.get());
                        pOutput.accept(ModBlocks.DIRTY_ROOF_TILE_STAIRS_BLUE.get());
                        pOutput.accept(ModBlocks.DIRTY_ROOF_TILE_STAIRS_YELLOW.get());
                        pOutput.accept(ModBlocks.BLOODY_ROOF_TILE_STAIRS_WHITE.get());
                        pOutput.accept(ModBlocks.BLOODY_ROOF_TILE_STAIRS_BLUE.get());
                        pOutput.accept(ModBlocks.BLOODY_ROOF_TILE_STAIRS_YELLOW.get());
                        pOutput.accept(ModBlocks.WET_ROOF_TILE_STAIRS_WHITE.get());
                        pOutput.accept(ModBlocks.WET_ROOF_TILE_STAIRS_BLUE.get());
                        pOutput.accept(ModBlocks.WET_ROOF_TILE_STAIRS_YELLOW.get());
                        pOutput.accept(ModBlocks.DAMP_ROOF_TILE_STAIRS_WHITE.get());
                        pOutput.accept(ModBlocks.DAMP_ROOF_TILE_STAIRS_BLUE.get());
                        pOutput.accept(ModBlocks.DAMP_ROOF_TILE_STAIRS_YELLOW.get());
                        pOutput.accept(ModBlocks.TORN_ROOF_TILE_STAIRS_WHITE.get());
                        pOutput.accept(ModBlocks.TORN_ROOF_TILE_STAIRS_BLUE.get());
                        pOutput.accept(ModBlocks.TORN_ROOF_TILE_STAIRS_YELLOW.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_TORN_ROOF_TILE_STAIRS_WHITE.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_TORN_ROOF_TILE_STAIRS_BLUE.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_TORN_ROOF_TILE_STAIRS_YELLOW.get());
                        pOutput.accept(ModBlocks.WEATHERED_ROOF_TILE_STAIRS_WHITE.get());
                        pOutput.accept(ModBlocks.WEATHERED_ROOF_TILE_STAIRS_BLUE.get());
                        pOutput.accept(ModBlocks.WEATHERED_ROOF_TILE_STAIRS_YELLOW.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_WEATHERED_ROOF_TILE_STAIRS_WHITE.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_WEATHERED_ROOF_TILE_STAIRS_BLUE.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_WEATHERED_ROOF_TILE_STAIRS_YELLOW.get());
                        pOutput.accept(ModBlocks.MISSING_ROOF_TILE_STAIRS_WHITE.get());
                        pOutput.accept(ModBlocks.MISSING_ROOF_TILE_STAIRS_BLUE.get());
                        pOutput.accept(ModBlocks.MISSING_ROOF_TILE_STAIRS_YELLOW.get());
                        // NoClip Roof Tile
                        pOutput.accept(ModBlocks.NOCLIP_ROOF_TILE_WHITE.get());
                        pOutput.accept(ModBlocks.NOCLIP_ROOF_TILE_BLUE.get());
                        pOutput.accept(ModBlocks.NOCLIP_ROOF_TILE_YELLOW.get());
                        // Ceiling Light
                        pOutput.accept(ModBlocks.CEILING_LIGHT_WHITE.get());
                        pOutput.accept(ModBlocks.CEILING_LIGHT_BLUE.get());
                        pOutput.accept(ModBlocks.CEILING_LIGHT_YELLOW.get());
                        // Baseboard
                        pOutput.accept(ModBlocks.BASEBOARD_WHITE.get());
                        pOutput.accept(ModBlocks.BASEBOARD_BLUE.get());
                        pOutput.accept(ModBlocks.BASEBOARD_YELLOW.get());
                        // Pool Tiles
                        pOutput.accept(ModBlocks.POOL_TILE_WHITE.get());
                        pOutput.accept(ModBlocks.POOL_TILE_BLUE.get());
                        pOutput.accept(ModBlocks.POOL_TILE_YELLOW.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_DIRTY_POOL_TILE_WHITE.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_DIRTY_POOL_TILE_BLUE.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_DIRTY_POOL_TILE_YELLOW.get());
                        pOutput.accept(ModBlocks.DIRTY_POOL_TILE_WHITE.get());
                        pOutput.accept(ModBlocks.DIRTY_POOL_TILE_BLUE.get());
                        pOutput.accept(ModBlocks.DIRTY_POOL_TILE_YELLOW.get());
                        // Pool Tile Stairs
                        pOutput.accept(ModBlocks.POOL_TILE_STAIRS_WHITE.get());
                        pOutput.accept(ModBlocks.POOL_TILE_STAIRS_BLUE.get());
                        pOutput.accept(ModBlocks.POOL_TILE_STAIRS_YELLOW.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_DIRTY_POOL_TILE_STAIRS_WHITE.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_DIRTY_POOL_TILE_STAIRS_BLUE.get());
                        pOutput.accept(ModBlocks.SLIGHTLY_DIRTY_POOL_TILE_STAIRS_YELLOW.get());
                        pOutput.accept(ModBlocks.DIRTY_POOL_TILE_STAIRS_WHITE.get());
                        pOutput.accept(ModBlocks.DIRTY_POOL_TILE_STAIRS_BLUE.get());
                        pOutput.accept(ModBlocks.DIRTY_POOL_TILE_STAIRS_YELLOW.get());
                        // Exhaust Fan
                        pOutput.accept(ModBlocks.EXHAUST_FAN.get());
                        // Grunge Blocks
                        pOutput.accept(ModBlocks.GRUNGE_A.get());
                        pOutput.accept(ModBlocks.GRUNGE_B.get());
                        pOutput.accept(ModBlocks.GRUNGE_C.get());
                        pOutput.accept(ModBlocks.GRUNGE_D.get());
                        pOutput.accept(ModBlocks.GRUNGE_E.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
