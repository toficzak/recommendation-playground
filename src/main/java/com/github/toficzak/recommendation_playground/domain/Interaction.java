package com.github.toficzak.recommendation_playground.domain;

import java.time.Instant;
import lombok.Getter;

public class Interaction {
    Long userId;
    @Getter
    Long movieId;
    InteractionType type;
    Instant timestamp;

    public Interaction(Long userId, Long movieId, InteractionType type, Instant timestamp) {
        this.userId = userId;
        this.movieId = movieId;
        this.type = type;
        this.timestamp = timestamp;
    }

    public boolean isPurchaseType() {
        return this.type == InteractionType.PURCHASE;
    }

}
