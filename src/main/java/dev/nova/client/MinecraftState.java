package dev.nova.client;

import net.minecraft.client.MinecraftClient;

final class MinecraftState {
    private MinecraftState() {}

    static boolean shouldRenderHud() {
        MinecraftClient client = MinecraftClient.getInstance();
        return client != null && client.player != null && client.world != null
            && !client.options.hudHidden;
    }
}
