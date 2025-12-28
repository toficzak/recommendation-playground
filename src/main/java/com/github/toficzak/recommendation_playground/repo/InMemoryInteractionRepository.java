package com.github.toficzak.recommendation_playground.repo;

import com.github.toficzak.recommendation_playground.entity.Interaction;
import com.github.toficzak.recommendation_playground.entity.InteractionType;
import java.time.Instant;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryInteractionRepository implements InteractionRepository {
    List<Interaction> interactions = List.of(

            // USER 1
            new Interaction(1L, 1L, InteractionType.VIEW,     Instant.parse("2024-01-01T09:00:00Z")),
            new Interaction(1L, 1L, InteractionType.PURCHASE, Instant.parse("2024-01-01T09:10:00Z")),
            new Interaction(1L, 2L, InteractionType.VIEW,     Instant.parse("2024-01-01T09:20:00Z")),
            new Interaction(1L, 3L, InteractionType.VIEW,     Instant.parse("2024-01-01T09:30:00Z")),
            new Interaction(1L, 3L, InteractionType.PURCHASE, Instant.parse("2024-01-01T09:45:00Z")),

            // USER 2
            new Interaction(2L, 1L, InteractionType.VIEW,     Instant.parse("2024-01-01T10:00:00Z")),
            new Interaction(2L, 4L, InteractionType.VIEW,     Instant.parse("2024-01-01T10:10:00Z")),
            new Interaction(2L, 4L, InteractionType.PURCHASE, Instant.parse("2024-01-01T10:25:00Z")),
            new Interaction(2L, 3L, InteractionType.VIEW,     Instant.parse("2024-01-01T10:35:00Z")),
            new Interaction(2L, 3L, InteractionType.PURCHASE, Instant.parse("2024-01-01T10:50:00Z")),

            // USER 3
            new Interaction(3L, 2L, InteractionType.VIEW,     Instant.parse("2024-01-02T08:00:00Z")),
            new Interaction(3L, 5L, InteractionType.VIEW,     Instant.parse("2024-01-02T08:10:00Z")),
            new Interaction(3L, 5L, InteractionType.PURCHASE, Instant.parse("2024-01-02T08:30:00Z")),
            new Interaction(3L, 1L, InteractionType.VIEW,     Instant.parse("2024-01-02T08:40:00Z")),
            new Interaction(3L, 1L, InteractionType.PURCHASE, Instant.parse("2024-01-02T08:55:00Z")),

            // USER 4
            new Interaction(4L, 3L, InteractionType.VIEW,     Instant.parse("2024-01-02T11:00:00Z")),
            new Interaction(4L, 6L, InteractionType.VIEW,     Instant.parse("2024-01-02T11:10:00Z")),
            new Interaction(4L, 6L, InteractionType.PURCHASE, Instant.parse("2024-01-02T11:25:00Z")),
            new Interaction(4L, 7L, InteractionType.VIEW,     Instant.parse("2024-01-02T11:35:00Z")),
            new Interaction(4L, 3L, InteractionType.PURCHASE, Instant.parse("2024-01-02T11:50:00Z")),

            // USER 5
            new Interaction(5L, 1L, InteractionType.VIEW,     Instant.parse("2024-01-03T07:00:00Z")),
            new Interaction(5L, 8L, InteractionType.VIEW,     Instant.parse("2024-01-03T07:10:00Z")),
            new Interaction(5L, 8L, InteractionType.PURCHASE, Instant.parse("2024-01-03T07:30:00Z")),
            new Interaction(5L, 3L, InteractionType.VIEW,     Instant.parse("2024-01-03T07:40:00Z")),
            new Interaction(5L, 3L, InteractionType.PURCHASE, Instant.parse("2024-01-03T07:55:00Z")),

            // USER 1 (continued)
            new Interaction(1L, 6L, InteractionType.VIEW,     Instant.parse("2024-01-03T09:00:00Z")),
            new Interaction(1L, 6L, InteractionType.PURCHASE, Instant.parse("2024-01-03T09:20:00Z")),
            new Interaction(1L, 9L, InteractionType.VIEW,     Instant.parse("2024-01-03T09:30:00Z")),

            // USER 2 (continued)
            new Interaction(2L, 1L, InteractionType.PURCHASE, Instant.parse("2024-01-03T10:00:00Z")),
            new Interaction(2L, 6L, InteractionType.VIEW,     Instant.parse("2024-01-03T10:15:00Z")),
            new Interaction(2L, 6L, InteractionType.PURCHASE, Instant.parse("2024-01-03T10:35:00Z")),

            // USER 3 (continued)
            new Interaction(3L, 3L, InteractionType.VIEW,     Instant.parse("2024-01-04T08:00:00Z")),
            new Interaction(3L, 3L, InteractionType.PURCHASE, Instant.parse("2024-01-04T08:20:00Z")),
            new Interaction(3L, 9L, InteractionType.VIEW,     Instant.parse("2024-01-04T08:30:00Z")),

            // USER 4 (continued)
            new Interaction(4L, 2L, InteractionType.VIEW,     Instant.parse("2024-01-04T11:00:00Z")),
            new Interaction(4L, 2L, InteractionType.PURCHASE, Instant.parse("2024-01-04T11:20:00Z")),
            new Interaction(4L, 10L, InteractionType.VIEW,    Instant.parse("2024-01-04T11:30:00Z")),

            // USER 5 (continued)
            new Interaction(5L, 4L, InteractionType.VIEW,     Instant.parse("2024-01-05T07:00:00Z")),
            new Interaction(5L, 4L, InteractionType.PURCHASE, Instant.parse("2024-01-05T07:20:00Z")),
            new Interaction(5L, 1L, InteractionType.VIEW,     Instant.parse("2024-01-05T07:30:00Z")),
            new Interaction(5L, 1L, InteractionType.PURCHASE, Instant.parse("2024-01-05T07:50:00Z"))
    );

    @Override
    public List<Interaction> findAll() {
        return interactions;
    }
}
