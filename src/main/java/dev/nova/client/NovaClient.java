package dev.nova.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class NovaClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
            if (screen instanceof TitleScreen) {
                int buttonWidth = 120;
                int x = scaledWidth / 2 - buttonWidth / 2;
                int y = scaledHeight / 4 + 108;

                screen.addDrawableChild(ButtonWidget.builder(
                    Text.literal("NOVA CLIENT"),
                    button -> client.setScreen(new NovaInfoScreen(screen))
                ).dimensions(x, y, buttonWidth, 20).build());
            }
        });

        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            if (MinecraftState.shouldRenderHud()) {
                drawContext.fill(8, 8, 126, 48, 0xB8141828);
                drawContext.fill(8, 8, 10, 48, 0xFF9B8CFF);
                drawContext.drawText(
                    net.minecraft.client.MinecraftClient.getInstance().textRenderer,
                    Text.literal("NOVA CLIENT"),
                    16, 14, 0xFFE7E4FF, false
                );
                drawContext.drawText(
                    net.minecraft.client.MinecraftClient.getInstance().textRenderer,
                    Text.literal("Visual HUD enabled"),
                    16, 29, 0xFFB8B8CC, false
                );
            }
        });
    }
}
