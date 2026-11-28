package com.rachapung.daycount;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;

@Mod(DayCountMod.MODID)
public class DayCountMod {
    public static final String MODID = "daycount";

    public DayCountMod() {
        if (FMLEnvironment.dist == Dist.CLIENT) {
            var modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
            modEventBus.addListener(KeyMappingHandler::registerKeys);

            MinecraftForge.EVENT_BUS.register(new HUDOverlayHandler());
            MinecraftForge.EVENT_BUS.register(new KeyMappingHandler());
        }
    }
}
