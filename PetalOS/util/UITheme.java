package util;

import java.awt.Color;
import java.awt.Font;

/**
 * Central color/font palette so every panel looks consistent.
 */
public class UITheme {

    // ---------- palette ----------
    public static final Color BG_MAIN = new Color(0xF7, 0xF3, 0xEC);   // warm off-white
    public static final Color BG_CARD = Color.WHITE;
    public static final Color ACCENT = new Color(0xB7, 0xC9, 0xA8);    // sage green
    public static final Color ACCENT_HOVER = new Color(0xA3, 0xB8, 0x96);
    public static final Color ACCENT_SOFT = new Color(0xE8, 0xEE, 0xE1);
    public static final Color TEXT_PRIMARY = new Color(0x3A, 0x3A, 0x3A);
    public static final Color TEXT_MUTED = new Color(0x8A, 0x8A, 0x8A);
    public static final Color STREAK_COLOR = new Color(0xE2, 0x96, 0x5B);  // warm flame/orange
    public static final Color DANGER_SOFT = new Color(0xE3, 0xA9, 0xA1);

    // ---------- fonts ----------
    private static final String UI_FONT_FAMILY = "Segoe UI";

    // Tries each emoji-capable font family in order and uses the first one
    // actually installed on this machine. Swing silently substitutes a
    // "logical" font (which usually can't render emoji, showing tofu/□)
    // when the requested family isn't found, so we check availability
    // ourselves instead of just hoping Segoe UI Emoji exists.
    private static final String[] EMOJI_FONT_CANDIDATES = {
            "Segoe UI Emoji",       // Windows
            "Noto Color Emoji",     // most Linux distros
            "Apple Color Emoji",    // macOS
            "Noto Emoji",           // monochrome fallback, still better than tofu
            "Segoe UI Symbol"
    };
    private static final String RESOLVED_EMOJI_FONT_FAMILY = resolveEmojiFont();

    private static String resolveEmojiFont() {
        java.util.Set<String> available = new java.util.HashSet<>(java.util.Arrays.asList(
                java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames()));
        for (String candidate : EMOJI_FONT_CANDIDATES) {
            if (available.contains(candidate)) {
                return candidate;
            }
        }
        return Font.SANS_SERIF; // last resort - still text, no tofu
    }

    public static Font titleFont(int size) {
        return new Font(UI_FONT_FAMILY, Font.BOLD, size);
    }

    public static Font bodyFont(int size) {
        return new Font(UI_FONT_FAMILY, Font.PLAIN, size);
    }

    public static Font emojiFont(int size) {
        return new Font(RESOLVED_EMOJI_FONT_FAMILY, Font.PLAIN, size);
    }
}
