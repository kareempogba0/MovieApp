package task.web;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import task.service.MovieService;

@Controller
public class HomeController {

    private final MovieService movieService;

    public HomeController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("welcomeMessage", "Welcome to Kareem'sMovieApp — plain Spring MVC demo.");
        model.addAttribute("featuredMovies", movieService.getFeaturedMovies(2));
        return "home";
    }
}
