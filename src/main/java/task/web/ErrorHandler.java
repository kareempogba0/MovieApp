package task.web;

import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ResponseStatus;
import task.exception.MovieNotFoundException;

import java.text.SimpleDateFormat;
import java.time.LocalDate;

@ControllerAdvice
public class ErrorHandler {

    @ExceptionHandler(MovieNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND) // send 404 instead of 200
    public String notFound(MovieNotFoundException ex, Model model) {
        model.addAttribute("message", ex.getMessage());
        return "movie-not-found";
    }

    @InitBinder
    public void initBinder(WebDataBinder binder) {
//        SimpleDateFormat fmt = new SimpleDateFormat("dd/MM/yyyy");
//        binder.registerCustomEditor(LocalDate.class, new CustomDateEditor(fmt, true));
        binder.setDisallowedFields("id");     // security: never bind this from the form
    }
}
