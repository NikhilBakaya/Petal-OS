package dao;

import model.Mood;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

/**
 * DAO for the mood_log table.
 */
public class MoodDAO {

    /** Saves (or overwrites) today's mood. */
    public void setMoodForDate(LocalDate date, Mood mood) {
        String sql = "INSERT INTO mood_log (mood_date, mood) VALUES (?, ?) "
                + "ON DUPLICATE KEY UPDATE mood = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDate(1, java.sql.Date.valueOf(date));
            stmt.setString(2, mood.getLabel());
            stmt.setString(3, mood.getLabel());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /** Returns the mood logged for the given date, or null if none was logged. */
    public Mood getMoodForDate(LocalDate date) {
        String sql = "SELECT mood FROM mood_log WHERE mood_date = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDate(1, java.sql.Date.valueOf(date));
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return Mood.fromLabel(rs.getString("mood"));
            }
            return null;

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}