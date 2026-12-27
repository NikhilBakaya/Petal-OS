package util;

import java.awt.Color;
import java.awt.Font;

/**
 * Central color/font palette so every panel looks consistent.
 * Same idea as the UITheme.java used in the Real Estate project,
 * adapted to a calmer, softer palette for a focus app.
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
    // "Segoe UI Emoji" renders color emoji correctly on Windows.
    // On other OSes Swing will fall back to a default font automatically
    // if this family isn't found, so this stays safe cross-platform.
    private static final String EMOJI_FONT_FAMILY = "Segoe UI Emoji";
    private static final String UI_FONT_FAMILY = "Segoe UI";

    public static Font titleFont(int size) {
        return new Font(UI_FONT_FAMILY, Font.BOLD, size);
    }

    public static Font bodyFont(int size) {
        return new Font(UI_FONT_FAMILY, Font.PLAIN, size);
    }

    public static Font emojiFont(int size) {
        return new Font(EMOJI_FONT_FAMILY, Font.PLAIN, size);
    }
}