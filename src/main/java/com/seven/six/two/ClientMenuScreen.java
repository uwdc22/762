package com.seven.six.two;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class ClientMenuScreen extends Screen {
    private final List<ButtonWidget> moduleButtons = new ArrayList<>();
    private static final int RED = 0xFF9E2424;
    private static final int PANEL = 0xE8171717;

    public ClientMenuScreen() { super(Text.literal("762 Client")); }

    @Override
    protected void init() {
        moduleButtons.clear();
        int x = this.width / 2 - 155;
        int y = this.height / 2 - 65;
        int i = 0;
        for (Map.Entry<String, Boolean> entry : ClientSettings.MODULES.entrySet()) {
            final String name = entry.getKey();
            int col = i % 2;
            int row = i / 2;
            ButtonWidget button = ButtonWidget.builder(label(name), b -> {
                ClientSettings.toggle(name);
                b.setMessage(label(name));
            }).dimensions(x + col * 160, y + row * 27, 150, 22).build();
            moduleButtons.add(button);
            addDrawableChild(button);
            i++;
        }
        addDrawableChild(ButtonWidget.builder(Text.literal("CLOSE"), b -> close())
                .dimensions(this.width / 2 - 45, y + 3 * 27 + 8, 90, 22).build());
    }

    private static Text label(String name) {
        return Text.literal((ClientSettings.enabled(name) ? "[ON] " : "[OFF] ") + name);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int left = this.width / 2 - 170;
        int top = this.height / 2 - 105;
        context.fill(left, top, left + 340, top + 205, PANEL);
        context.fill(left, top, left + 340, top + 3, RED);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("762"), this.width / 2, top + 12, 0xFFFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("CLIENT  •  1.21.11 FABRIC"), this.width / 2, top + 29, 0xFFBBBBBB);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("Right Shift  •  Toggle menu"), this.width / 2, top + 181, 0xFF999999);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() { return false; }
}
