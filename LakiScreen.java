package com.lakiclient;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class LakiScreen extends Screen {
    private long openedAt;
    private int panelX, panelY, panelW, panelH;

    private static final int PURPLE = 0xFF9B5CFF;
    private static final int PANEL = 0xF20D0A1D;
    private static final int CARD = 0xE51A1235;

    public LakiScreen() {
        super(Text.literal("LakiClient"));
    }

    @Override
    protected void init() {
        openedAt = System.currentTimeMillis();
        panelW = Math.min(430, this.width - 32);
        panelH = 250;
        panelX = (this.width - panelW) / 2;
        panelY = (this.height - panelH) / 2;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // Dim the game world and draw a subtle purple atmosphere.
        context.fill(0, 0, width, height, 0x99060412);
        int elapsed = (int) Math.min(255, (System.currentTimeMillis() - openedAt) * 2);
        int alpha = LakiClient.isInterfaceAnimationEnabled() ? elapsed : 255;
        int glow = (alpha << 24) | 0x6B2BBD;
        context.fill(panelX - 3, panelY - 3, panelX + panelW + 3, panelY + panelH + 3, glow);
        context.fill(panelX, panelY, panelX + panelW, panelY + panelH, PANEL);
        context.fill(panelX, panelY, panelX + panelW, panelY + 2, PURPLE);

        context.drawTextWithShadow(textRenderer, Text.literal("LakiClient"), panelX + 22, panelY + 18, 0xFFFFFFFF);
        context.drawTextWithShadow(textRenderer, Text.literal("VISUALS  •  CLIENT MENU"), panelX + 22, panelY + 38, 0xFFBDA5FF);
        context.fill(panelX + 18, panelY + 60, panelX + panelW - 18, panelY + 61, 0x665F3B91);

        int rowY = panelY + 82;
        context.fill(panelX + 18, rowY, panelX + panelW - 18, rowY + 62, CARD);
        context.fill(panelX + 18, rowY, panelX + 21, rowY + 62, PURPLE);
        context.drawTextWithShadow(textRenderer, Text.literal("✦  Анимация интерфейса"), panelX + 32, rowY + 13, 0xFFFFFFFF);
        context.drawTextWithShadow(textRenderer, Text.literal("Плавное открытие и переходы"), panelX + 32, rowY + 32, 0xFFB7A9D7);

        boolean enabled = LakiClient.isInterfaceAnimationEnabled();
        int switchX = panelX + panelW - 76;
        int switchY = rowY + 20;
        context.fill(switchX, switchY, switchX + 48, switchY + 22, enabled ? 0xFF873BEB : 0xFF49445B);
        int knobX = enabled ? switchX + 28 : switchX + 4;
        context.fill(knobX, switchY + 4, knobX + 16, switchY + 18, 0xFFFFFFFF);

        context.drawTextWithShadow(textRenderer, Text.literal("LakiClient  •  Right Shift"), panelX + 22, panelY + panelH - 28, 0xFF8F83A9);
        context.drawTextWithShadow(textRenderer, Text.literal("Нажми вне окна или ESC, чтобы закрыть"), panelX + 22, panelY + panelH - 15, 0xFF756A8E);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int rowY = panelY + 82;
        int switchX = panelX + panelW - 84;
        if (button == 0 && mouseX >= panelX + 18 && mouseX <= panelX + panelW - 18
                && mouseY >= rowY && mouseY <= rowY + 62) {
            LakiClient.toggleInterfaceAnimation();
            return true;
        }
        if (button == 0 && (mouseX < panelX || mouseX > panelX + panelW || mouseY < panelY || mouseY > panelY + panelH)) {
            close();
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() { return false; }
}
