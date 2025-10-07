import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MovieCatalog catalog = new MovieCatalog();

        // Directors
        Director nolan = new Director("Christopher Nolan");
        Director spielberg = new Director("Steven Spielberg");

        // Actors
        Actor leo = new Actor("Leonardo DiCaprio");
        Actor hardy = new Actor("Tom Hardy");
        Actor matthew = new Actor("Matthew McConaughey");
        Actor tomHanks = new Actor("Tom Hanks");

        // Movies
        Movie inception = new Movie("Inception", "Sci-Fi", nolan, Arrays.asList(leo, hardy));
        Movie interstellar = new Movie("Interstellar", "Sci-Fi", nolan, Arrays.asList(matthew, hardy));
        Movie catchMeIfYouCan = new Movie("Catch Me If You Can", "Drama", spielberg, Arrays.asList(leo, tomHanks));

        // Add movies to catalog
        catalog.addMovie(inception);
        catalog.addMovie(interstellar);
        catalog.addMovie(catchMeIfYouCan);

        // Test features
        catalog.listAllMovies();
        System.out.println();
        catalog.searchByGenre("Sci-Fi");
        System.out.println();
        catalog.searchByDirector("Christopher Nolan");
        System.out.println();
        catalog.listMoviesByActor("Leonardo DiCaprio");
    }

    }
