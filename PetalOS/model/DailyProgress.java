package model;

import java.time.LocalDate;

/**
 * Represents one day's worth of focus-session progress.
 * Garden stage is derived, not stored, so the growth rule can change
 * in one place (GardenStage) without touching the database.
 */
public class DailyProgress {

    private LocalDate date;
    private int sessionsCompleted;

    public DailyProgress(LocalDate date, int sessionsCompleted) {
        this.date = date;
        this.sessionsCompleted = sessionsCompleted;
    }

    public LocalDate getDate() {
        return date;
    }

    public int getSessionsCompleted() {
        return sessionsCompleted;
    }

    public void setSessionsCompleted(int sessionsCompleted) {
        this.sessionsCompleted = sessionsCompleted;
    }
}