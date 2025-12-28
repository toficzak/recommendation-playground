package com.github.toficzak.recommendation_playground.repo;

import com.github.toficzak.recommendation_playground.entity.Movie;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryMovieRepository implements MovieRepository {

    private static final List<Movie> movies = List.of(
            new Movie(1L, "The Shawshank Redemption"),
            new Movie(2L, "The Godfather"),
            new Movie(3L, "The Dark Knight"),
            new Movie(4L, "Pulp Fiction"),
            new Movie(5L, "Forrest Gump"),
            new Movie(6L, "Inception"),
            new Movie(7L, "Fight Club"),
            new Movie(8L, "The Matrix"),
            new Movie(9L, "Interstellar"),
            new Movie(10L, "Gladiator")
    );


    @Override
    public List<Movie> findAll() {
        return movies;
    }
}
