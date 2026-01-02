package com.github.toficzak.recommendation_playground.repo.impl;

import com.github.toficzak.recommendation_playground.domain.Movie;
import com.github.toficzak.recommendation_playground.repo.MovieRepository;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

@Repository
@Profile("!test")
public class NoOpMovieRepository implements MovieRepository {

    @Override
    public List<Movie> findAll() {
        return List.of();
    }
}
