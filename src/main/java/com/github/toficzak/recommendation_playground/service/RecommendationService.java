package com.github.toficzak.recommendation_playground.service;

import java.util.List;

public interface RecommendationService {
    List<Long> recommendForUser(Long userId);
}
