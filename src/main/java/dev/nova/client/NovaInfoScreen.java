package dev.nova.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class NovaInfoScreen extends Screen {
    private final Screen parent;

    public NovaInfoScreen(Screen parent) {
        super(Text.literal("NOVA CLIENT"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int buttonWidth = 120;
        int x = this.width / 2 - buttonWidth / 2;
        int y = this.height / 2 + 42;

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("BACK"),
            button -> this.client.setScreen(parent)
        ).dimensions(x, y, buttonWidth, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);

        int panelWidth = 300;
        int panelHeight = 150;
        int left = (this.width - panelWidth) / 2;
        int top = (this.height - panelHeight) / 2 - 12;

        context.fill(left, top, left + panelWidth, top + panelHeight, 0xE8141828);
        context.fill(left, top, left + panelWidth, top + 2, 0xFF9B8CFF);
        context.drawCenteredTextWithShadow(this.textRenderer,
            Text.literal("N O V A   C L I E N T"),
            this.width / 2, top + 24, 0xFFE7E4FF);
        context.drawCenteredTextWithShadow(this.textRenderer,
            Text.literal("A clean client-side experience"),
            this.width / 2, top + 55, 0xFFB8B8CC);
        context.drawCenteredTextWithShadow(this.textRenderer,
            Text.literal("Minecraft 1.21.4  •  Fabric"),
            this.width / 2, top + 73, 0xFF8F91A8);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
