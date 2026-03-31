package main.java.com.careerforge.strategy;

import main.java.com.careerforge.decorator.BaseApplication;
import main.java.com.careerforge.factory.JobPosting;

/**
 * A concrete strategy that checks if the job's location matches a preferred location.
 * It gives a high score for "Remote" jobs as a generally good match.
 */
public class LocationMatchStrategy implements RecommendationStrategy {
    private String preferredLocation;

    public LocationMatchStrategy(String preferredLocation) {
        this.preferredLocation = preferredLocation;
    }

    @Override
    public int calculateScore(BaseApplication application) {
        JobPosting job = application.getJob();
        if (job.getLocation() == null) return 0;
        if (job.getLocation().equalsIgnoreCase(preferredLocation)) return 100;
        if (job.getLocation().equalsIgnoreCase("Remote")) return 80;
        return 0;
    }
}