package com.github.toficzak.recommendation_playground.repo.impl;

import com.github.toficzak.recommendation_playground.domain.Interaction;
import com.github.toficzak.recommendation_playground.repo.InteractionRepository;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

@Repository
@Profile("!test")
public class NoOpInteractionRepository implements InteractionRepository {
    @Override
    public List<Interaction> findAll() {
        return List.of();
    }
}
