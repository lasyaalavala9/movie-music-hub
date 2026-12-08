
import java.util.ArrayList;
import java.util.Comparator;

public class MovieManager {

    private ArrayList<Movie> movies = new ArrayList<>();

    public void addMovie(Movie movie) {
        movies.add(movie);
        System.out.println("Movie added successfully!");
    }

    public void viewMovies() {

        if (movies.isEmpty()) {
            System.out.println("No movies available.");
            return;
        }

        for (Movie movie : movies) {
            movie.display();
        }
    }

    public void searchMovie(String name) {

        boolean found = false;

        for (Movie movie : movies) {

            if (movie.getName().equalsIgnoreCase(name)) {
                movie.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Movie not found.");
        }
    }

    public void rateMovie(String name, double rating) {

        if (rating < 0 || rating > 10) {
            System.out.println("Rating must be between 0 and 10.");
            return;
        }

        for (Movie movie : movies) {

            if (movie.getName().equalsIgnoreCase(name)) {
                movie.setRating(rating);
                System.out.println("Rating updated!");
                return;
            }
        }

        System.out.println("Movie not found.");
    }

    public void topRatedMovies() {

        ArrayList<Movie> sorted = new ArrayList<>(movies);

        sorted.sort(
            Comparator.comparingDouble(Movie::getRating).reversed()
        );

        for (Movie movie : sorted) {
            movie.display();
        }
    }

    public void recommendByGenre(String genre) {

        boolean found = false;

        for (Movie movie : movies) {

            if (movie.getGenre().equalsIgnoreCase(genre)) {
                movie.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No movies found for this genre.");
        }
    }
}
