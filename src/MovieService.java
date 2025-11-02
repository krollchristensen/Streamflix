package org.example.streamflix;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Service-lag: én metode = én SQL-forespørgsel.
 * Al SQL er samlet her, så Main/UI er fri for databasekode.
 */
public class MovieService {
    private final Db db;
    public MovieService(Db db) { this.db = db; }

    /**
     * 0) Forbindelsestest (første menupunkt)
     * Viser tydeligt om URL/USER/PASS er korrekt.
     */
    public void testConnection() {
        try (Connection c = db.get()) {
            DatabaseMetaData md = c.getMetaData();
            System.out.println("✅ Forbindelse OK: " + md.getURL());
            System.out.println("   Driver: " + md.getDriverName() + " - " + md.getDriverVersion());
        } catch (Exception e) {
            System.out.println("❌ Forbindelse FEJL: " + e.getMessage());
            System.out.println("Tip: Tjek URL/USER/PASS og at MySQL kører.");
        }
    }

    /**
     * Eksempelmetode (færdig): udskriv alle film.
     * try-with-resources lukker ps/rs automatisk.
     */
    public void printAll() throws Exception {
        String sql = "SELECT id, title, genre, release_year, rating FROM movies ORDER BY id";
        try (Connection c = db.get();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("id | title | genre | year | rating");
            while (rs.next()) {
                int id = rs.getInt("id");
                String title = rs.getString("title");
                String genre = rs.getString("genre");
                int year = rs.getInt("release_year");
                double rating = rs.getDouble("rating");
                System.out.printf("%d | %s | %s | %d | %.1f%n", id, title, genre, year, rating);
            }
        }
    }

    /**
     * 1) TODO: Find film for en bestemt genre.
     * Læringspunkt: WHERE genre = ? og binding med ps.setString(1, genre).
     */
    public List<Movie> findByGenre(String genre) throws Exception {
        String sql = "SELECT id, title, genre, release_year, rating " +
                     "FROM movies WHERE genre = ? ORDER BY rating DESC";
        try (Connection c = db.get();
             PreparedStatement ps = c.prepareStatement(sql)) {

            // TODO: bind parameteren
            // ps.setString(1, genre);

            try (ResultSet rs = ps.executeQuery()) {
                List<Movie> out = new ArrayList<>();
                while (rs.next()) {
                    // TODO: læs kolonner og opret Movie-objekt
                    // int id = rs.getInt("id");
                    // String title = rs.getString("title");
                    // int year = rs.getInt("release_year");
                    // double rating = rs.getDouble("rating");
                    // out.add(new Movie(id, title, genre, year, rating));
                }
                return out;
            }
        }
    }

    /**
     * 2) TODO: Indsæt ny film med PreparedStatement
     * Læringspunkt: INSERT med ?-parametre. Returnér antal påvirkede rækker.
     */
    public int insert(Movie m) throws Exception {
        String sql = "INSERT INTO movies (title, genre, release_year, rating) VALUES (?, ?, ?, ?)";
        try (Connection c = db.get();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            // TODO: bind alle 4 parametre:
            // ps.setString(1, m.getTitle());
            // ps.setString(2, m.getGenre());
            // ps.setInt(3, m.getReleaseYear());
            // ps.setDouble(4, m.getRating());

            int rows = ps.executeUpdate();

            // BONUS: Vis det genererede id (hvis relevant for jer)
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    int newId = keys.getInt(1);
                    System.out.println("Indsat id = " + newId);
                }
            }
            return rows;
        }
    }

    /**
     * 3) TODO: Find film udgivet efter et givent år
     * Læringspunkt: WHERE release_year > ? og sortering efter nyere år.
     */
    public List<Movie> findAfterYear(int year) throws Exception {
        String sql = "SELECT id, title, genre, release_year, rating " +
                     "FROM movies WHERE release_year > ? ORDER BY release_year DESC";
        try (Connection c = db.get();
             PreparedStatement ps = c.prepareStatement(sql)) {

            // TODO: ps.setInt(1, year);
            // TODO: byg liste som i findByGenre
            return List.of(); // ret til jeres liste
        }
    }

    /**
     * 4) TODO: Find film hvor titel matcher mønster
     * Læringspunkt: LIKE '%tekst%' — husk at give mønsteret inkl. % fra Main.
     */
    public List<Movie> findTitleLike(String pattern) throws Exception {
        String sql = "SELECT id, title, genre, release_year, rating " +
                     "FROM movies WHERE title LIKE ? ORDER BY title";
        try (Connection c = db.get();
             PreparedStatement ps = c.prepareStatement(sql)) {

            // TODO: ps.setString(1, pattern); // fx "%Star%"
            // TODO: byg liste
            return List.of();
        }
    }
}
