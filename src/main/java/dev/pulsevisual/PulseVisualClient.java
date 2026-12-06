package dev.pulsevisual;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;

public class PulseVisualClient implements ClientModInitializer {
    public static final String MOD_ID = "pulsevisual";
    private static final String WATERMARK_NAME = "Pulse Visual";

    @Override
    public void onInitializeClient() {
        HudElementRegistry.attachElementAfter(
                VanillaHudElements.MISC_OVERLAYS,
                Identifier.of(MOD_ID, "watermark"),
                PulseVisualClient::renderWatermark
        );
    }

    private static void renderWatermark(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.options.hudHidden || mc.player == null) return;

        TextRenderer font = mc.textRenderer;

        // Smooth pulse between purple and light violet
        double t = (Math.sin(Util.getMeasuringTimeMs() / 400.0) + 1.0) / 2.0;
        int r = (int) (140 + 80 * t);
        int g = (int) (60 + 90 * t);
        int b = 255;
        int color = 0xFF000000 | (r << 16) | (g << 8) | b;

        String nick = mc.player.getName().getString();
        int fps = mc.getCurrentFps();
        int ping = 0;
        if (mc.getNetworkHandler() != null) {
            PlayerListEntry entry = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
            if (entry != null) ping = entry.getLatency();
        }
        Text label = Text.literal(WATERMARK_NAME + " | " + nick + " | " + fps + " FPS | " + ping + " ms");

        int w = font.getWidth(label);
        int h = font.fontHeight;
        // Top center of the screen
        int x = (context.getScaledWindowWidth() - w) / 2;
        int y = 6;

        // Background plate + pulsing accent bar
        context.fill(x - 3, y - 3, x + w + 4, y + h + 3, 0x90000000);
        context.fill(x - 3, y - 3, x - 1, y + h + 3, color);

        context.drawTextWithShadow(font, label, x + 2, y, color);
    }
}
