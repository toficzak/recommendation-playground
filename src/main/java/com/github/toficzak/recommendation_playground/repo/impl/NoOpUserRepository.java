package com.github.toficzak.recommendation_playground.repo.impl;

import com.github.toficzak.recommendation_playground.domain.User;
import com.github.toficzak.recommendation_playground.repo.UserRepository;
import java.util.Optional;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

@Repository
@Profile("!test")
public class NoOpUserRepository implements UserRepository {

    @Override
    public Optional<User> findById(Long id) {
        return Optional.empty();
    }
}
