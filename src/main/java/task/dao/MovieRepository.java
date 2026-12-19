package task.dao;

import org.springframework.stereotype.Repository;
import task.model.Movie;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class MovieRepository {
    private final Map<Integer, Movie> movies = new LinkedHashMap<>();
    private final AtomicInteger seq = new AtomicInteger(100);

    public MovieRepository() {
        add(new Movie(1, "Inception", 2010, LocalDate.MIN,"Sci-Fi", "Christopher Nolan",
                "A thief who steals corporate secrets through dream-sharing technology."));
        add(new Movie(2, "Spirited Away", 2001, LocalDate.MAX, "Animation", "Hayao Miyazaki",
                "A young girl enters a world of spirits and must find a way to free her parents."));
        add(new Movie(3, "Parasite", 2019, LocalDate.now(), "Thriller", "Bong Joon-ho",
                "Greed and class discrimination threaten a newly formed symbiotic relationship."));
        add(new Movie(4, "The Dark Knight", 2008, LocalDate.EPOCH, "Action", "Christopher Nolan",
                "Batman faces the Joker, a criminal mastermind plunging Gotham into chaos."));
    }

    private void add(Movie movie) {
        movies.put(movie.getId(), movie);
    }

    public List<Movie> findAll() {
        return new ArrayList<>(movies.values());
    }

    public List<Movie> findFeatured(int limit) {
        List<Movie> all = findAll();
        return all.subList(0, Math.min(limit, all.size()));
    }

    public Optional<Movie> findById(int id) {
        return Optional.ofNullable(movies.get(id));
    }

    public Movie save(Movie movie) {
        if (movie.getId() == 0) {
            movie.setId(seq.incrementAndGet());
        }
        movies.put(movie.getId(), movie);
        return movie;
    }
}
