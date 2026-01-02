package com.github.toficzak.recommendation_playground;

import com.github.toficzak.recommendation_playground.domain.Interaction;
import com.github.toficzak.recommendation_playground.domain.Movie;
import com.github.toficzak.recommendation_playground.domain.User;
import java.util.List;
import java.util.Map;
import org.springframework.context.annotation.Bean;

@org.springframework.boot.test.context.TestConfiguration
public class IntegrationTestConfiguration {
    @Bean
    List<Movie> testMovies() {
        return TestMovies.create();
    }

    @Bean
    List<Interaction> testInteractions() {
        return TestInteractions.create();
    }

    @Bean
    Map<Long, User> testUsers() {
        return TestUsers.create();
    }

}
