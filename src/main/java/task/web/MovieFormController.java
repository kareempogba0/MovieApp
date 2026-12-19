package task.web;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import task.model.Movie;
import task.service.MovieService;

@Controller
@RequestMapping("/movies")
public class MovieFormController {

    private final MovieService movieService;

    public MovieFormController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping
    public String listMovies(Model model) {
        model.addAttribute("movies", movieService.getAllMoviesSortedByTitle());
        return "movies";
    }

    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("movie", new Movie());
        return "movie-form";
    }

    @PostMapping
    public String createMovie(@Valid @ModelAttribute("movie") Movie movie,
                              BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "movie-form";
        }
        movieService.addMovie(movie);
        return "redirect:/movies";
    }
}