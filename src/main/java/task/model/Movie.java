package task.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;

public class Movie {
    private int id;

    @NotBlank(message = "Title is required")
    private String title;

    @Min(value = 1, message = "Episodes count must be at least 1")
    private int episodes;

    @PastOrPresent(message = "Release date can't be in the future")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate releaseDate;

    private String genre;
    private String director;
    private String synopsis;

    public Movie() {}

    public Movie(int id, String title, int episodes, LocalDate releaseDate,
                 String genre, String director, String synopsis) {
        this.id = id;
        this.title = title;
        this.episodes = episodes;
        this.releaseDate = releaseDate;
        this.genre = genre;
        this.director = director;
        this.synopsis = synopsis;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public int getEpisodes() { return episodes; }
    public void setEpisodes(int episodes) { this.episodes = episodes; }

    public LocalDate getReleaseDate() { return releaseDate; }
    public void setReleaseDate(LocalDate releaseDate) { this.releaseDate = releaseDate; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }

    public String getSynopsis() { return synopsis; }
    public void setSynopsis(String synopsis) { this.synopsis = synopsis; }
}