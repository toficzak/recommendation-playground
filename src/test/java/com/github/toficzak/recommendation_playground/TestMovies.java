package com.github.toficzak.recommendation_playground;

import com.github.toficzak.recommendation_playground.domain.Movie;
import java.util.List;

public class TestMovies {

    public static List<Movie> create() {
        return movies;
    }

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
}
