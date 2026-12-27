package model;

/**
 * The four mood options and PetalOS's gentle response to each.
 */
public enum Mood {
    SLEEPY("Sleepy", "☁️", "Rest is productive too. Even a short session is a win today."),
    MOTIVATED("Motivated", "🌟", "Love this energy - let's put it into one focused session."),
    ANGRY("Angry", "🔥", "That's a lot to carry. A short focus session can help the noise settle."),
    SAD("Sad", "🤍", "Thanks for being honest about that. No pressure today - just show up gently.");

    private final String label;
    private final String emoji;
    private final String response;

    Mood(String label, String emoji, String response) {
        this.label = label;
        this.emoji = emoji;
        this.response = response;
    }

    public String getLabel() {
        return label;
    }

    public String getEmoji() {
        return emoji;
    }

    public String getResponse() {
        return response;
    }

    /** Looks up a Mood by its stored label (e.g. from the database). Returns null if not found. */
    public static Mood fromLabel(String label) {
        if (label == null) {
            return null;
        }
        for (Mood mood : values()) {
            if (mood.label.equalsIgnoreCase(label)) {
                return mood;
            }
        }
        return null;
    }
}