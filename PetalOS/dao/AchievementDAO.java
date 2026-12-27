package dao;

import util.DBConnection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/**
 * DAO for the achievements table. Each badge (identified by a short key
 * like "first_bloom") is recorded once, the first time it's earned, so
 * the Garden tab can show which badges are unlocked and since when.
 */
public class AchievementDAO {

    /** All achievement_keys currently unlocked. */
    public Set<String> getUnlockedKeys() {
        String sql = "SELECT achievement_key FROM achievements";
        Set<String> keys = new HashSet<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                keys.add(rs.getString("achievement_key"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return keys;
    }

    /**
     * Records a badge as earned if it isn't already, using today's date.
     * Safe to call every time the condition is met - duplicates are ignored
     * via the UNIQUE constraint on achievement_key.
     */
    public void unlock(String achievementKey, LocalDate earnedDate) {
        String sql = "INSERT INTO achievements (achievement_key, earned_date) VALUES (?, ?) "
                + "ON DUPLICATE KEY UPDATE achievement_key = achievement_key";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, achievementKey);
            stmt.setDate(2, Date.valueOf(earnedDate));
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
