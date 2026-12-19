package task.exception;

public class MovieNotFoundException extends RuntimeException {
    private final int movieId;

    public MovieNotFoundException(int movieId) {
        super("Movie not found with id: " + movieId);
        this.movieId = movieId;
    }

    public int getMovieId() {
        return movieId;
    }
}