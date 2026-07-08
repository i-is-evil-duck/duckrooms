package com.j3ly.duckrooms.client;

import com.j3ly.duckrooms.DuckRooms;
import com.j3ly.duckrooms.config.DuckRoomsConfig;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.AddPackFindersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLPaths;

import java.nio.file.Path;

@Mod.EventBusSubscriber(modid = DuckRooms.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ResourcePackLoader {

    @SubscribeEvent
    public static void onAddPackFinders(AddPackFindersEvent event) {
        if (event.getPackType() == PackType.CLIENT_RESOURCES) {
            DuckRoomsConfig.TextureResolution resolution = DuckRoomsConfig.TEXTURE_RESOLUTION.get();
            String packName = "duckrooms_" + resolution.getFolderName();
            Path packPath = FMLPaths.GAMEDIR.get().resolve("resourcepacks/" + packName);

            if (packPath.toFile().exists()) {
                event.addRepositorySource(consumer -> {
                    Pack pack = Pack.readMetaAndCreate(
                            packName,
                            Component.literal("DuckRooms " + resolution.getFolderName()),
                            false,
                            path -> new PathPackResources(packName, packPath, false),
                            PackType.CLIENT_RESOURCES,
                            Pack.Position.TOP,
                            PackSource.BUILT_IN
                    );
                    if (pack != null) {
                        consumer.accept(pack);
                    }
                });
            }
        }
    }
}
