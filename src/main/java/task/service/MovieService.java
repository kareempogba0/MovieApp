package task.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import task.dao.MovieRepository;
import task.exception.MovieNotFoundException;
import task.model.Movie;
import java.util.*;

@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public Movie addMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    public List<Movie> getFeaturedMovies(int limit) {
        if (limit <= 0) {
            return List.of();
        }
        return movieRepository.findFeatured(limit);
    }

    public List<Movie> getAllMoviesSortedByTitle() {
        return movieRepository.findAll().stream()
                .sorted(Comparator.comparing(Movie::getTitle))
                .toList();
    }

    public Movie getMovieById(int id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new MovieNotFoundException(id));
    }
}
