package main.java.com.careerforge.strategy;

import main.java.com.careerforge.decorator.BaseApplication;

/**
 * The Strategy interface for defining different algorithms to calculate
 * an application's match score.
 */
public interface RecommendationStrategy {
    int calculateScore(BaseApplication application);
}