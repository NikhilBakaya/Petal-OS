package util;

/**
 * App-wide constants that don't belong to any one class.
 * Kept separate from UITheme so purely non-visual settings
 * (durations, limits) don't get mixed in with colors/fonts.
 */
public class Constants {

    private Constants() {
        // utility class - not meant to be instantiated
    }

    /** Preset focus session lengths offered on the Focus tab, in minutes. */
    public static final int[] FOCUS_DURATIONS_MINUTES = {15, 25, 35};

    /** Bounds for the custom duration field on the Focus tab. */
    public static final int CUSTOM_DURATION_MIN_MINUTES = 1;
    public static final int CUSTOM_DURATION_MAX_MINUTES = 180;

    /** Sessions needed to reach each GardenStage - kept here for reference;
     *  the authoritative rule still lives in GardenStage.fromSessions(). */
    public static final int SESSIONS_FOR_BUD = 1;
    public static final int SESSIONS_FOR_BLOOM = 2;
}
