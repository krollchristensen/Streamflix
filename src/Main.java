package org.example.streamflix;

import java.util.List;
import java.util.Scanner;

/**
 * UI-lag (konsol):
 * - Indeholder ingen SQL.
 * - Kalder kun service-metoder.
 * - Har en meget enkel menu for at holde fokus på SQL-læring.
 */
public class Main {
    public static void main(String[] args) throws Exception {
        Db db = new Db();
        MovieService service = new MovieService(db);
        Scanner in = new Scanner(System.in);

        while (true) {
            System.out.println("""
                --- StreamFlix (JDBC intro) ---
                1) Test DB-forbindelse
                2) Vis alle film
                3) (TODO) Find film efter genre
                4) (TODO) Indsæt ny film
                5) (TODO) Find film hvor år > ?
                6) (TODO) Find film hvor title LIKE ?
                0) Afslut
                Valg: """);
            String choice = in.nextLine().trim();

            switch (choice) {
                case "0" -> { System.out.println("Farvel!"); return; }

                case "1" -> service.testConnection();

                case "2" -> service.printAll();

                case "3" -> {
                    System.out.print("Genre: ");
                    String g = in.nextLine();
                    // TODO: kald service.findByGenre(g) og print resultat
                    // List<Movie> list = service.findByGenre(g);
                    // print(list);
                }

                case "4" -> {
                    // Inputvalidering light: safe parsers undgår crash ved tastefejl
                    System.out.print("Title: ");  String t = in.nextLine();
                    System.out.print("Genre: ");  String g = in.nextLine();
                    System.out.print("År: ");     int y = safeInt(in.nextLine(), 2000);
                    System.out.print("Rating: "); double r = safeDouble(in.nextLine(), 7.0);

                    // TODO: kald service.insert(new Movie(t, g, y, r));
                    // int rows = service.insert(new Movie(t, g, y, r));
                    // System.out.println("Indsat rækker: " + rows + "\n");
                }

                case "5" -> {
                    System.out.print("År > ");
                    int year = safeInt(in.nextLine(), 2015);
                    // TODO: List<Movie> list = service.findAfterYear(year); print(list);
                }

                case "6" -> {
                    System.out.print("Mønster (fx %Star%): ");
                    String pattern = in.nextLine();
                    // TODO: List<Movie> list = service.findTitleLike(pattern); print(list);
                }

                default -> System.out.println("Ugyldigt valg.\n");
            }
        }
    }

    // Ensartet udskrivning — separeret af hensyn til læsbarhed
    private static void print(List<Movie> movies) {
        System.out.println("id | title | genre | year | rating");
        for (Movie m : movies) System.out.println(m);
        System.out.println("(antal: " + movies.size() + ")\n");
    }

    // Små hjælpere der gør menuen robust mod fejlinput
    private static int safeInt(String s, int fallback) {
        try { return Integer.parseInt(s); } catch (Exception e) { return fallback; }
    }
    private static double safeDouble(String s, double fallback) {
        try { return Double.parseDouble(s); } catch (Exception e) { return fallback; }
    }
}
