package org.example.streamflix;

/**
 * Model/DTO for en række i movies-tabellen.
 * Fordele: stærk type, pæn udskrivning, nem at bære rundt i koden.
 */
public class Movie {
    private int id;
    private String title;
    private String genre;
    private int releaseYear;
    private double rating;

    public Movie(int id, String title, String genre, int releaseYear, double rating) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.releaseYear = releaseYear;
        this.rating = rating;
    }
    public Movie(String title, String genre, int releaseYear, double rating) {
        this(0, title, genre, releaseYear, rating);
    }

    // Gettere — behøver ikke settere i denne introopgave
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public int getReleaseYear() { return releaseYear; }
    public double getRating() { return rating; }

    @Override
    public String toString() {
        // Ensartet udskrift i konsollen
        return String.format("%d | %s | %s | %d | %.1f",
                id, title, genre, releaseYear, rating);
    }
}
