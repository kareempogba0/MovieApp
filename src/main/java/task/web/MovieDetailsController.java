package task.web;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseStatus;
import task.exception.MovieNotFoundException;
import task.model.Movie;
import task.service.MovieService;

@Controller
public class MovieDetailsController {

    private final MovieService movieService;

    public MovieDetailsController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping("/movies/{id}")
    public String movieDetails(@PathVariable("id") int id, Model model) {
        model.addAttribute("movie", movieService.getMovieById(id));
        return "movie-details";
    }

//    @ExceptionHandler(MovieNotFoundException.class)
//    @ResponseStatus(HttpStatus.NOT_FOUND)
//    public String handleMovieNotFound(MovieNotFoundException ex, Model model) {
//        model.addAttribute("movieId", ex.getMovieId());
//        model.addAttribute("errorMessage", ex.getMessage());
//        return "movie-not-found";
//    }
}
