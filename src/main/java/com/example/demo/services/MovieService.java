package com.example.demo.services;

import com.example.demo.models.Movie;
import com.example.demo.repositories.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private GeminiService geminiService;

    public Movie addMovie(Movie movie) {
        String description = geminiService.generateDescription(movie.getName());
        movie.setDescription(description);
        return movieRepository.save(movie);
    }
}
