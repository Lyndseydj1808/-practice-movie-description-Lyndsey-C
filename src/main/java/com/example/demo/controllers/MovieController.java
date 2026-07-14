package com.example.demo.controllers;

import com.example.demo.models.Movie;
import com.example.demo.repositories.MovieRepository;
import com.example.demo.services.MovieService;
import jakarta.persistence.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MovieController {
    @Autowired
    private MovieRepository movieRepository;
    @Autowired
    private MovieService movieService;

    @GetMapping
    public String renderForm() {
        return """
                <h1>Enter Movie</h1>
                
                <form method="post">
                <label>Movie Title:
                <input type="text" name="name">
                <label>Rating:
                <input type="int" name="rating">
                <input type="submit">
                </form>
                """;
    }

    @PostMapping
    public String handleForm(Movie movie) {
        movieService.addMovie(movie);
        return movie.getName() + " has been added. AI generated description: " + movie.getDescription();
    }

    @GetMapping("/movies")
    public List<Movie> getMovies() {return movieRepository.findAll(); }
}