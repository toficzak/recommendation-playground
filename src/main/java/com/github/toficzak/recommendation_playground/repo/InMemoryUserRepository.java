package com.github.toficzak.recommendation_playground.repo;

import com.github.toficzak.recommendation_playground.entity.User;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Repository;


@Repository
public class InMemoryUserRepository implements UserRepository {

    private final Map<Long, User> users = Map.of(
            1L, new User(1L),
            2L, new User(2L),
            3L, new User(3L),
            4L, new User(4L),
            5L, new User(5L),
            6L, new User(6L),
            7L, new User(7L),
            8L, new User(8L),
            9L, new User(9L),
            10L, new User(10L)
    );

    @Override
    public Optional<User> findById(Long id) {
        if (!users.containsKey(id)) {
            IO.println("No user: " + id);
            return Optional.empty();
        }
        return Optional.of(users.get(id));
    }
}
