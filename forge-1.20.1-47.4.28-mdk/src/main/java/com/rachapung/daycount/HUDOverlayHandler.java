package com.rachapung.daycount;

import com.mojang.blaze3d.vertex.PoseStack;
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
        PoseStack pose = guiGraphics.pose();

        pose.pushPose();
        pose.translate(12, 12, 0);
        pose.scale(KeyMappingHandler.hudScale, KeyMappingHandler.hudScale, 1.0f);

        // วันที่: สีขาว
        guiGraphics.drawString(font, dayComponent, 0, 0, 0xFFFFFF, true);
        // เวลา: สีแดง
        guiGraphics.drawString(font, timeComponent, 0, 14, 0xFF3333, true);

        pose.popPose();
    }
}
