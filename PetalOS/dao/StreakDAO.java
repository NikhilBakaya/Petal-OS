package dao;

import model.StreakInfo;
import util.DBConnection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * DAO for the single-row streak_info table (id is always 1).
 */
public class StreakDAO {

    public StreakInfo getStreakInfo() {
        String sql = "SELECT current_streak, last_active_date FROM streak_info WHERE id = 1";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                int streak = rs.getInt("current_streak");
                Date lastActive = rs.getDate("last_active_date");
                LocalDate lastActiveDate = (lastActive != null) ? lastActive.toLocalDate() : null;
                return new StreakInfo(streak, lastActiveDate);
            }
            return new StreakInfo(0, null);

        } catch (SQLException e) {
            e.printStackTrace();
            return new StreakInfo(0, null);
        }
    }

    private void saveStreakInfo(int streak, LocalDate lastActiveDate) {
        String sql = "UPDATE streak_info SET current_streak = ?, last_active_date = ? WHERE id = 1";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, streak);
            if (lastActiveDate != null) {
                stmt.setDate(2, Date.valueOf(lastActiveDate));
            } else {
                stmt.setNull(2, java.sql.Types.DATE);
            }
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Call this once on app startup. If more than one full day was missed
     * since the last active date, the streak resets gently to 0.
     */
    public void resetStreakIfDayMissed(LocalDate today) {
        StreakInfo info = getStreakInfo();
        if (info.getLastActiveDate() == null) {
            return;
        }
        long gap = ChronoUnit.DAYS.between(info.getLastActiveDate(), today);
        if (gap > 1) {
            saveStreakInfo(0, info.getLastActiveDate());
        }
    }

    /**
     * Call this whenever a focus session completes.
     * - Same day as last active date: streak unchanged (already counted today).
     * - Exactly one day after last active date: streak continues (+1).
     * - Any bigger gap, or no previous date: streak restarts at 1.
     */
    public void registerSessionCompleted(LocalDate today) {
        StreakInfo info = getStreakInfo();
        LocalDate lastActive = info.getLastActiveDate();

        if (lastActive != null && lastActive.isEqual(today)) {
            return; // already counted today
        }

        int newStreak;
        if (lastActive == null) {
            newStreak = 1;
        } else {
            long gap = ChronoUnit.DAYS.between(lastActive, today);
            newStreak = (gap == 1) ? info.getCurrentStreak() + 1 : 1;
        }

        saveStreakInfo(newStreak, today);
    }
}