package task.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.Controller;
import task.service.MovieService;

@Component("/movies")
public class MovieListController implements Controller {

    private final MovieService movieService;

    public MovieListController(MovieService movieService) {
        this.movieService = movieService;
    }

    @Nullable
    @Override
    public ModelAndView handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
        ModelAndView mav = new ModelAndView("movies");
        mav.addObject("movies", movieService.getAllMoviesSortedByTitle());
        return mav;
    }
}
