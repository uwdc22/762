package com.seven.six.two;

import java.util.LinkedHashMap;
import java.util.Map;

/** Settings shown by the 762 menu. These are UI toggles, not implemented gameplay modules. */
public final class ClientSettings {
    private ClientSettings() {}

    public static final Map<String, Boolean> MODULES = new LinkedHashMap<>();
    static {
        MODULES.put("Entity Highlights", false);
        MODULES.put("Tracers", false);
        MODULES.put("Waypoint Labels", false);
        MODULES.put("Fullbright", false);
        MODULES.put("Third Person Spin", false);
        MODULES.put("Cosmetic Preview", false);
        MODULES.put("HUD Editor", false);
        MODULES.put("Keystrokes HUD", false);
    }

    public static boolean enabled(String name) {
        return MODULES.getOrDefault(name, false);
    }

    public static void toggle(String name) {
        MODULES.computeIfPresent(name, (key, value) -> !value);
    }
}
