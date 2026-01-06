package db;

import java.sql.*;
import java.util.*;

public class HighScoreManager {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/gamingschema";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";
    private static final String TABLE_NAME = "HighScores";
    private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";

    public HighScoreManager() {
        try {
            Class.forName(DRIVER_CLASS);
            createTable();
        } catch (ClassNotFoundException e) {
            System.err.println("CRITICAL: MySQL JDBC driver not found. Please add the Connector/J JAR to your classpath.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Database error during initialization. Ensure MySQL is running and the database exists: " + e.getMessage());
        }
    }

    private void createTable() throws SQLException {
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             Statement stmt = conn.createStatement()) {

            String sql = "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + " (" +
                    "PlayerName VARCHAR(255) NOT NULL," +
                    "LevelsSolved INT NOT NULL," +
                    "TimeElapsed DOUBLE NOT NULL)";

            stmt.execute(sql);
        }
    }

    public void saveHighScore(String name, int levels, double time) {
        String sql = "INSERT INTO " + TABLE_NAME + " (PlayerName, LevelsSolved, TimeElapsed) VALUES (?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setInt(2, levels);
            pstmt.setDouble(3, time);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error saving high score: " + e.getMessage());
        }
    }

    public List<HighScoreEntry> getTopScores() {
        List<HighScoreEntry> scores = new ArrayList<>();

        String sql = "SELECT PlayerName, LevelsSolved, TimeElapsed FROM " + TABLE_NAME +
                " ORDER BY LevelsSolved DESC, TimeElapsed ASC LIMIT 10";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String name = rs.getString("PlayerName");
                int levels = rs.getInt("LevelsSolved");
                double time = rs.getDouble("TimeElapsed");
                scores.add(new HighScoreEntry(name, levels, time));
            }

        } catch (SQLException e) {
            System.err.println("Error retrieving high scores: " + e.getMessage());
        }

        return scores;
    }
}