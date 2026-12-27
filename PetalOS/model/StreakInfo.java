package model;

import java.time.LocalDate;

/**
 * Holds the current streak count and the last date a session was completed.
 */
public class StreakInfo {

    private int currentStreak;
    private LocalDate lastActiveDate;

    public StreakInfo(int currentStreak, LocalDate lastActiveDate) {
        this.currentStreak = currentStreak;
        this.lastActiveDate = lastActiveDate;
    }

    public int getCurrentStreak() {
        return currentStreak;
    }

    public void setCurrentStreak(int currentStreak) {
        this.currentStreak = currentStreak;
    }

    public LocalDate getLastActiveDate() {
        return lastActiveDate;
    }

    public void setLastActiveDate(LocalDate lastActiveDate) {
        this.lastActiveDate = lastActiveDate;
    }
}