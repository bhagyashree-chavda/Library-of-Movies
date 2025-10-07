import java.util.List;

class Movie {
    private String title;
    private String genre;
    private Director director;
    private List<Actor> actors;

    public Movie(String title, String genre, Director director, List<Actor> actors) {
        this.title = title;
        this.genre = genre;
        this.director = director;
        this.actors = actors;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public Director getDirector() {
        return director;
    }

    public List<Actor> getActors() {
        return actors;
    }

    @Override
    public String toString() {
        return "Movie: " + title + " | Genre: " + genre + " | Director: " + director + " | Actors: " + actors;
    }
}
