import java.util.HashMap;
import java.util.Map;

class MovieCatalog {
    private final Map<String, Movie> movies = new HashMap<>();

    // Add movie
    public void addMovie(Movie movie) {
        movies.put(movie.getTitle(), movie);
    }

    // Search by genre
    public void searchByGenre(String genre) {
        System.out.println("Movies in genre: " + genre);
        movies.forEach((title, movie) -> {
            if (movie.getGenre().equalsIgnoreCase(genre)) {
                System.out.println(movie);
            }
        });
    }

    // Search by director
    public void searchByDirector(String directorName) {
        System.out.println("Movies directed by: " + directorName);
        movies.forEach((title, movie) -> {
            if (movie.getDirector().getName().equalsIgnoreCase(directorName)) {
                System.out.println(movie);
            }
        });
    }

    // List movies by actor
    public void listMoviesByActor(String actorName) {
        System.out.println("Movies featuring: " + actorName);
        movies.forEach((title, movie) -> {
            for (Actor actor : movie.getActors()) {
                if (actor.getName().equalsIgnoreCase(actorName)) {
                    System.out.println(movie);
                    break; // Stop checking other actors for this movie
                }
            }
        });
    }

    // List all movies
    public void listAllMovies() {
        System.out.println("All Movies:");
        movies.forEach((title, movie) -> System.out.println(movie));
    }
}
