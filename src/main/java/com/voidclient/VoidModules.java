package com.voidclient;

/** Client-side utility module settings. These toggles do not automate combat. */
public final class VoidModules {
    private VoidModules() {}

    public static boolean hud = true;
    public static boolean totemAlert = true;
    public static boolean elytraStatus = true;
    public static boolean playerList = false;
    public static boolean criticalIndicator = true;
    public static boolean cpsDisplay = true;

    public static boolean toggle(String id) {
        switch (id) {
            case "hud" -> hud = !hud;
            case "totem" -> totemAlert = !totemAlert;
            case "elytra" -> elytraStatus = !elytraStatus;
            case "players" -> playerList = !playerList;
            case "crit" -> criticalIndicator = !criticalIndicator;
            case "cps" -> cpsDisplay = !cpsDisplay;
            default -> { return false; }
        }
        return true;
    }

    public static boolean enabled(String id) {
        return switch (id) {
            case "hud" -> hud;
            case "totem" -> totemAlert;
            case "elytra" -> elytraStatus;
            case "players" -> playerList;
            case "crit" -> criticalIndicator;
            case "cps" -> cpsDisplay;
            default -> false;
        };
    }
}
