package com.github.toficzak.recommendation_playground.repo;

import com.github.toficzak.recommendation_playground.entity.User;
import java.util.Optional;

public interface UserRepository {
    Optional<User> findById(Long id);
}
