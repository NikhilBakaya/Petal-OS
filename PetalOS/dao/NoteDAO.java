package dao;

import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * DAO for the single-row notes table (id is always 1).
 */
public class NoteDAO {

    public String getNotes() {
        String sql = "SELECT content FROM notes WHERE id = 1";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                String content = rs.getString("content");
                return (content != null) ? content : "";
            }
            return "";

        } catch (SQLException e) {
            e.printStackTrace();
            return "";
        }
    }

    public void saveNotes(String content) {
        String sql = "UPDATE notes SET content = ? WHERE id = 1";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, content);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void clearNotes() {
        saveNotes("");
    }
}