package model;

/**
 * The three growth stages of today's garden.
 * Thresholds live here in one place - change GardenStage.fromSessions()
 * if the growth rule should ever change.
 */
public enum GardenStage {
    SEED("🌱", "Seed"),
    BUD("🌿", "Bud"),
    BLOOM("🌷", "Bloom");

    private final String emoji;
    private final String label;

    GardenStage(String emoji, String label) {
        this.emoji = emoji;
        this.label = label;
    }

    public String getEmoji() {
        return emoji;
    }

    public String getLabel() {
        return label;
    }

    /** 0 sessions -> Seed, 1 session -> Bud, 2+ sessions -> Bloom */
    public static GardenStage fromSessions(int sessions) {
        if (sessions >= 2) {
            return BLOOM;
        } else if (sessions == 1) {
            return BUD;
        } else {
            return SEED;
        }
    }
}