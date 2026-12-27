package dao;

import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

/**
 * DAO for the daily_progress table.
 * Follows the same PreparedStatement-only pattern used across other projects.
 */
public class ProgressDAO {

    /** Returns how many sessions were completed on the given date (0 if no row yet). */
    public int getSessionsForDate(LocalDate date) {
        String sql = "SELECT sessions_completed FROM daily_progress WHERE progress_date = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDate(1, java.sql.Date.valueOf(date));
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("sessions_completed");
            }
            return 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    /** Increments today's session count, creating the row if it doesn't exist yet. */
    public void incrementSessionsForDate(LocalDate date) {
        String sql = "INSERT INTO daily_progress (progress_date, sessions_completed) "
                + "VALUES (?, 1) "
                + "ON DUPLICATE KEY UPDATE sessions_completed = sessions_completed + 1";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDate(1, java.sql.Date.valueOf(date));
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}