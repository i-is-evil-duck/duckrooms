package com.j3ly.duckrooms.config;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;

@Mod.EventBusSubscriber(modid = "duckrooms", bus = Mod.EventBusSubscriber.Bus.MOD)
public class DuckRoomsConfig {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.EnumValue<TextureResolution> TEXTURE_RESOLUTION;

    public enum TextureResolution {
        x32("32x"),
        x256("256x"),
        x512("512x");

        private final String folderName;

        TextureResolution(String folderName) {
            this.folderName = folderName;
        }

        public String getFolderName() {
            return folderName;
        }
    }

    static {
        BUILDER.push("DuckRooms Settings");

        TEXTURE_RESOLUTION = BUILDER
                .comment("Texture resolution for DuckRooms blocks.",
                        "Options: x32, x256, x512",
                        "Requires game restart to take full effect.")
                .defineEnum("textureResolution", TextureResolution.x32);

        BUILDER.pop();
        SPEC = BUILDER.build();
    }

    @SubscribeEvent
    public static void onLoad(ModConfigEvent.Loading event) {
    }

    @SubscribeEvent
    public static void onReload(ModConfigEvent.Reloading event) {
    }
}
