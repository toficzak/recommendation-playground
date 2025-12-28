package com.github.toficzak.recommendation_playground.repo;

import com.github.toficzak.recommendation_playground.entity.Interaction;
import java.util.List;

public interface InteractionRepository {
    List<Interaction> findAll();
}
