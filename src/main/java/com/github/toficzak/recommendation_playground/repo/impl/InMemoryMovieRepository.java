package com.github.toficzak.recommendation_playground.repo.impl;

import com.github.toficzak.recommendation_playground.domain.Movie;
import com.github.toficzak.recommendation_playground.repo.MovieRepository;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

@Repository
@Profile("test")
public class InMemoryMovieRepository implements MovieRepository {

    private final List<Movie> movies;

    public InMemoryMovieRepository(List<Movie> movies) {
        this.movies = movies;
    }

    @Override
    public List<Movie> findAll() {
        return movies;
    }
}
