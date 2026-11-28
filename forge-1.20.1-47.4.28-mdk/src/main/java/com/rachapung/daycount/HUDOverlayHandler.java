package com.rachapung.daycount;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class HUDOverlayHandler {

    private static final ResourceLocation SARANGHEYO_FONT = new ResourceLocation(DayCountMod.MODID, "sarangheyo");

    @SubscribeEvent
    public void onRenderGui(RenderGuiOverlayEvent.Post event) {
        if (!KeyMappingHandler.showHud || event.getOverlay() != VanillaGuiOverlay.HOTBAR.type()) {
            return;
        }

        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null || mc.options.hideGui) {
            return;
        }

        long dayTime = mc.level.getDayTime();
        long day = (dayTime / 24000L) + 1;

        long timeOfDay = dayTime % 24000L;
        int hours = (int) ((timeOfDay / 1000L + 6) % 24);
        int minutes = (int) ((timeOfDay % 1000L) * 60 / 1000L);

        Style customFontStyle = Style.EMPTY.withFont(SARANGHEYO_FONT);

        Component dayComponent = Component.literal(String.format("วันที่ %d", day)).withStyle(customFontStyle);
        Component timeComponent = Component.literal(String.format("%02d:%02d", hours, minutes)).withStyle(customFontStyle);

        GuiGraphics guiGraphics = event.getGuiGraphics();
        Font font = mc.font;

        int x = 10;
        int y = 10;

        // วันที่: สีขาว
        guiGraphics.drawString(font, dayComponent, x, y, 0xFFFFFF, true);
        // เวลา: สีแดง
        guiGraphics.drawString(font, timeComponent, x, y + 14, 0xFF3333, true);
    }
}
