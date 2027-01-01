package com.seven.six.two;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** A lightweight custom screen. It deliberately avoids renderBackground()/blur to prevent
 * the "Can only blur once per frame" crash seen in earlier builds. */
public final class ClientMenuScreen extends Screen {
    private static final int RED = 0xFF9B252B;
    private static final int RED_BRIGHT = 0xFFE0444B;
    private static final int BG = 0xF20A0A0D;
    private static final int PANEL = 0xF218181D;
    private static final int PANEL_ALT = 0xFF202027;
    private static final int MUTED = 0xFF96969F;

    private final List<ButtonWidget> dynamicButtons = new ArrayList<>();
    private String selectedCategory = "Visuals";

    public ClientMenuScreen() {
        super(Text.literal("762 Client"));
    }

    @Override
    protected void init() {
        clearChildren();
        dynamicButtons.clear();

        int left = Math.max(12, this.width / 2 - 230);
        int top = Math.max(12, this.height / 2 - 145);
        int sidebarX = left + 12;
        int sidebarY = top + 67;

        addDrawableChild(ButtonWidget.builder(Text.literal("VISUALS"), b -> select("Visuals"))
                .dimensions(sidebarX, sidebarY, 104, 22).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("PLAYER"), b -> select("Player"))
                .dimensions(sidebarX, sidebarY + 29, 104, 22).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("HUD"), b -> select("HUD"))
                .dimensions(sidebarX, sidebarY + 58, 104, 22).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("MISC"), b -> select("Misc"))
                .dimensions(sidebarX, sidebarY + 87, 104, 22).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("CLOSE"), b -> close())
                .dimensions(sidebarX, top + 250, 104, 22).build());

        buildModuleButtons(left, top);
    }

    private void select(String category) {
        selectedCategory = category;
        init();
    }

    private void buildModuleButtons(int left, int top) {
        int startX = left + 140;
        int startY = top + 83;
        int index = 0;
        for (Map.Entry<String, Boolean> entry : ClientSettings.MODULES.entrySet()) {
            String name = entry.getKey();
            if (!belongsToCategory(name, selectedCategory)) continue;
            int col = index % 2;
            int row = index / 2;
            int x = startX + col * 148;
            int y = startY + row * 48;
            ButtonWidget button = ButtonWidget.builder(toggleLabel(name), b -> {
                ClientSettings.toggle(name);
                b.setMessage(toggleLabel(name));
            }).dimensions(x, y, 136, 25).build();
            dynamicButtons.add(button);
            addDrawableChild(button);
            index++;
        }
    }

    private static boolean belongsToCategory(String name, String category) {
        return switch (category) {
            case "Visuals" -> name.equals("Entity Highlights") || name.equals("Tracers") || name.equals("Waypoint Labels");
            case "Player" -> name.equals("Fullbright") || name.equals("Third Person Spin") || name.equals("Cosmetic Preview");
            case "HUD" -> name.equals("HUD Editor") || name.equals("Keystrokes HUD");
            default -> false;
        };
    }

    private static Text toggleLabel(String name) {
        return Text.literal((ClientSettings.enabled(name) ? "[ON]  " : "[OFF] ") + name);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // Draw our own opaque background. Do not call renderBackground: that can request blur.
        context.fill(0, 0, this.width, this.height, 0xB9000000);

        int left = this.width / 2 - 230;
        int top = this.height / 2 - 145;
        int right = left + 460;
        int bottom = top + 290;

        context.fill(left, top, right, bottom, BG);
        context.fill(left, top, right, top + 3, RED_BRIGHT);
        context.fill(left, top + 3, left + 126, bottom, PANEL);
        context.fill(left + 126, top + 3, left + 127, bottom, RED);
        context.fill(left + 140, top + 48, right - 12, top + 72, PANEL_ALT);

        context.drawTextWithShadow(this.textRenderer, Text.literal("762"), left + 15, top + 15, 0xFFFFFFFF);
        context.drawTextWithShadow(this.textRenderer, Text.literal("CLIENT"), left + 52, top + 17, RED_BRIGHT);
        context.drawTextWithShadow(this.textRenderer, Text.literal("FABRIC 1.21.11"), right - 105, top + 17, MUTED);
        context.drawTextWithShadow(this.textRenderer, Text.literal("MODULES  /  " + selectedCategory.toUpperCase()), left + 142, top + 55, 0xFFFFFFFF);
        context.drawTextWithShadow(this.textRenderer, Text.literal("Choose a category, then toggle a setting"), left + 142, top + 34, MUTED);
        context.drawTextWithShadow(this.textRenderer, Text.literal("762  •  RIGHT SHIFT TO OPEN"), left + 142, bottom - 20, MUTED);
        context.drawTextWithShadow(this.textRenderer, Text.literal("v1.0.1"), left + 14, bottom - 20, MUTED);

        // Selected category marker.
        int markerY = switch (selectedCategory) {
            case "Visuals" -> top + 67;
            case "Player" -> top + 96;
            case "HUD" -> top + 125;
            default -> top + 154;
        };
        context.fill(left + 8, markerY, left + 11, markerY + 22, RED_BRIGHT);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
