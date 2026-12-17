package com.voidclient;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class VoidMenuScreen extends Screen {
    public VoidMenuScreen() {
        super(Component.literal("VOID CLIENT"));
    }

    @Override
    protected void init() {
        int panelWidth = 340;
        int left = (this.width - panelWidth) / 2;
        int top = Math.max(12, (this.height - 270) / 2);
        int buttonWidth = 145;
        int gap = 10;
        int x1 = left + 18;
        int x2 = x1 + buttonWidth + gap;
        int y = top + 65;

        addToggle("hud", "HUD", x1, y, buttonWidth);
        addToggle("totem", "Totem uyarısı", x2, y, buttonWidth);
        addToggle("elytra", "Elytra durumu", x1, y + 30, buttonWidth);
        addToggle("players", "Oyuncu listesi", x2, y + 30, buttonWidth);
        addToggle("crit", "Kritik göstergesi", x1, y + 60, buttonWidth);
        addToggle("cps", "CPS göstergesi", x2, y + 60, buttonWidth);

        this.addRenderableWidget(Button.builder(Component.literal("Kapat"), b -> this.onClose())
                .bounds(left + 18, top + 222, panelWidth - 36, 22).build());
    }

    private void addToggle(String id, String label, int x, int y, int width) {
        this.addRenderableWidget(Button.builder(toggleText(id, label), button -> {
            VoidModules.toggle(id);
            button.setMessage(toggleText(id, label));
        }).bounds(x, y, width, 22).build());
    }

    private Component toggleText(String id, String label) {
        boolean enabled = VoidModules.enabled(id);
        return Component.literal(label + "  [" + (enabled ? "ON" : "OFF") + "]");
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics, mouseX, mouseY, partialTick);
        int panelWidth = 340;
        int panelHeight = 270;
        int left = (this.width - panelWidth) / 2;
        int top = (this.height - panelHeight) / 2;

        graphics.fill(left, top, left + panelWidth, top + panelHeight, 0xEE101014);
        graphics.fill(left, top, left + panelWidth, top + 4, 0xFFFF3030);
        graphics.drawCenteredString(this.font, "VOID CLIENT", this.width / 2, top + 15, 0xFFFF4444);
        graphics.drawCenteredString(this.font, "Fabric 1.21.11  |  RED / BLACK", this.width / 2, top + 33, 0xFFDDDDDD);
        graphics.drawString(this.font, "UTILITY MODULES", left + 18, top + 52, 0xFFFF6666);
        graphics.drawCenteredString(this.font, "Right Shift: open / close", this.width / 2, top + 252, 0xFFAAAAAA);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
