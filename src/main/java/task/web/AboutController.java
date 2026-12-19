package task.web;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.HttpRequestHandler;
import task.service.MovieService;

import java.io.IOException;

@Component("/about")
public class AboutController implements HttpRequestHandler {

    @Override
    public void handleRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("appName", "Kareem'sMovieApp");
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/about.jsp");
        dispatcher.forward(request, response);
    }
}
