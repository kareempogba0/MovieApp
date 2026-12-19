# Kareem'sMovieApp (Spring MVC Movie Management)

A Spring MVC web application for browsing, inspecting, and adding movies with Jakarta Bean Validation, ISO `LocalDate` binding, global exception handling, shared JSP fragments, and a dark-theme stylesheet.

## Tech Stack

- **Language & Runtime:** Java (OpenJDK 24) / Apache Maven
- **Web Framework:** Spring Framework 6 (Spring MVC, `@EnableWebMvc`, `FormattingConversionService`)
- **Validation:** Jakarta Bean Validation (`@Valid`, `@PastOrPresent`, `BindingResult`)
- **Views:** Jakarta EE JSP / JSTL (`InternalResourceViewResolver` with `JstlView`), `nav.jspf`, Spring `<form:form>`
- **Container / Deployment:** Apache Tomcat 10.1 via Cargo Maven Plugin (`mvc-task1.war`)
- **Persistence:** In-memory `MovieRepository` with `AtomicInteger` ID generation

## Project Structure

```text
src/main/
├── java/task/
│   ├── config/
│   │   └── WebConfig.java              # @EnableWebMvc, @ComponentScan, ViewResolver, formatters, resources, interceptors
│   ├── dao/
│   │   └── MovieRepository.java        # In-memory store with AtomicInteger IDs
│   ├── exception/
│   │   └── MovieNotFoundException.java
│   ├── interceptor/
│   │   └── LoggingInterceptor.java
│   ├── model/
│   │   └── Movie.java                  # releaseDate (LocalDate), @PastOrPresent, @DateTimeFormat
│   ├── service/
│   │   └── MovieService.java
│   └── web/
│       ├── AboutController.java        # HttpRequestHandler (/about)
│       ├── ErrorHandler.java           # @ControllerAdvice (404 handler, disallowed "id" field)
│       ├── HomeController.java         # Featured movies (/)
│       ├── MovieDetailsController.java # Movie details (/movies/{id})
│       └── MovieFormController.java    # List (/movies), form (GET /movies/new), create (POST /movies)
│       └── MovieListController.java    # List all of the movies (/movies)
└── webapp/
    ├── resources/css/app.css           # Shared dark-theme stylesheet
    └── WEB-INF/views/
        ├── nav.jspf                    # Shared header & navigation fragment
        ├── home.jsp
        ├── movies.jsp
        ├── movie-details.jsp
        ├── movie-form.jsp
        ├── movie-not-found.jsp
        └── about.jsp