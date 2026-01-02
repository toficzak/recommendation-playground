package com.github.toficzak.recommendation_playground.repo.impl;

import com.github.toficzak.recommendation_playground.domain.User;
import com.github.toficzak.recommendation_playground.repo.UserRepository;
import java.util.Map;
import java.util.Optional;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;


@Repository
@Profile("test")
public class InMemoryUserRepository implements UserRepository {

    private final Map<Long, User> users;

    public InMemoryUserRepository(Map<Long, User> users) {
        this.users = users;
    }

    @Override
    public Optional<User> findById(Long id) {
        if (!users.containsKey(id)) {
            IO.println("No user: " + id);
            return Optional.empty();
        }
        return Optional.of(users.get(id));
    }
}
