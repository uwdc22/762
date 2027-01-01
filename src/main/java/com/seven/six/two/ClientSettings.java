package com.seven.six.two;

import java.util.LinkedHashMap;
import java.util.Map;

/** In-memory settings for the initial 762 interface. */
public final class ClientSettings {
    private ClientSettings() {}
    public static final Map<String, Boolean> MODULES = new LinkedHashMap<>();
    static {
        MODULES.put("ESP Overlay", false);
        MODULES.put("Tracers", false);
        MODULES.put("Base Markers", false);
        MODULES.put("Fullbright", false);
        MODULES.put("Third-person Spin (visual)", false);
        MODULES.put("Cosmetic Preview", false);
    }
    public static boolean enabled(String name) { return MODULES.getOrDefault(name, false); }
    public static void toggle(String name) { MODULES.computeIfPresent(name, (k, v) -> !v); }
}
