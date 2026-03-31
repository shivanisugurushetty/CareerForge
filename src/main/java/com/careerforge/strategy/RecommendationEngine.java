package main.java.com.careerforge.strategy;

import main.java.com.careerforge.decorator.BaseApplication;

import java.util.Comparator;
import java.util.List;

/**
 * The Context class that uses a RecommendationStrategy to score and recommend applications.
 * The strategy can be changed at runtime to alter the recommendation logic.
 */
public class RecommendationEngine {
    private RecommendationStrategy strategy;

    public RecommendationEngine(RecommendationStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(RecommendationStrategy strategy) {
        this.strategy = strategy;
    }

    public void recommend(List<BaseApplication> applications) {
        System.out.println("\n--- Running Recommendation Engine with " + strategy.getClass().getSimpleName() + " ---");
        applications.stream()
                .sorted(Comparator.comparingInt(strategy::calculateScore).reversed())
                .forEach(app -> System.out.printf("Score: %-3d | Application: %s for %s%n", strategy.calculateScore(app), app.getApplicationId(), app.getJob().getTitle()));
        System.out.println("--- Engine finished ---");
    }
}