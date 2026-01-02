package com.github.toficzak.recommendation_playground.service;

import com.github.toficzak.recommendation_playground.domain.Interaction;
import com.github.toficzak.recommendation_playground.repo.InteractionRepository;
import com.github.toficzak.recommendation_playground.repo.UserRepository;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class PopularityBasedRecommendationService implements RecommendationService {

    private final InteractionRepository interactionRepository;
    private final UserRepository userRepository;

    public PopularityBasedRecommendationService(InteractionRepository interactionRepository, UserRepository userRepository) {
        this.interactionRepository = interactionRepository;
        this.userRepository = userRepository;
    }

    @Override
    public List<Long> recommendForUser(Long userId) {

        if (userRepository.findById(userId).isEmpty()) {
            return topPopularMovies();
        }

        return topPopularMovies();
    }

    private List<Long> topPopularMovies() {
        return interactionRepository.findAll().stream()
                .filter(Interaction::isPurchaseType)
                .collect(Collectors.groupingBy(
                        Interaction::getMovieId,
                        Collectors.counting()
                ))
                .entrySet().stream()
                .sorted(Map.Entry.<Long, Long>comparingByValue().reversed())
                .limit(5)
                .map(Map.Entry::getKey)
                .toList();
    }
}
