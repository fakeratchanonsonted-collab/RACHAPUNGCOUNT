package com.rachapung.daycount;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import org.lwjgl.glfw.GLFW;

public class KeyMappingHandler {
    public static boolean showHud = true;

    public static final KeyMapping TOGGLE_HUD_KEY = new KeyMapping(
            "key.daycount.toggle_hud",
            KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_H,
            "key.categories.daycount"
    );

    public static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(TOGGLE_HUD_KEY);
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            while (TOGGLE_HUD_KEY.consumeClick()) {
                showHud = !showHud;
            }
        }
    }
}
