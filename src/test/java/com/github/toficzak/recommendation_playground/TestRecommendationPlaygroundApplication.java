package com.github.toficzak.recommendation_playground;

import org.springframework.boot.SpringApplication;

public class TestRecommendationPlaygroundApplication {

	static void main(String[] args) {
		SpringApplication.from(RecommendationPlaygroundApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
