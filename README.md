# Movie Store – Recommendation-Oriented Playground

## Goal

This project is a backend playground for experimenting with recommendation systems
in the context of an online movie store.

The main focus is not on building a full e-commerce solution, but on designing
a backend architecture that allows easy iteration on recommendation strategies,
from simple heuristics to more advanced ML-based approaches.

The project intentionally keeps the commerce domain minimal in order to emphasize
recommendation-related problems such as data modeling, offline vs online inference,
and system boundaries.

## Non-goals

- user authentication and authorization
- payments and order processing
- frontend or UI layer
- production-grade ML pipelines

## High-level architecture

The system consists of a core movie store service responsible for the main domain
(movies, users, interactions) and a separate recommendation layer.

Recommendations are accessed via a dedicated facade service, which abstracts
the underlying recommendation logic from the main application. This allows the
recommendation system to evolve independently and supports both online inference
and offline batch processing.

Offline recommendation jobs are handled by a Python-based service, responsible
for batch computations and model generation.

## Recommendation ideas

Initial recommendation strategies are intentionally simple and serve as baselines:

- "users who bought X also bought Y"
- popular movies per category
- bestsellers
- (future) user and movie embeddings

## Tech stack

- Java/Kotlin + Spring Boot – HTTP APIs and domain logic
- Python – offline batch processing and recommendation jobs
- MongoDB – flexible data storage for rapid experimentation and evolving schemas

## Architecture

![recommendation-architecture](./docs/img/recommendation-arch-1.drawio.png)