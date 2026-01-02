package com.github.toficzak.recommendation_playground.repo;

import com.github.toficzak.recommendation_playground.domain.Movie;
import java.util.List;

public interface MovieRepository {
    List<Movie> findAll();
}
