package main.java.com.careerforge.strategy;

import main.java.com.careerforge.decorator.BaseApplication;
import main.java.com.careerforge.model.Student;

/**
 * A concrete strategy that checks if the applicant's major matches a target major.
 */
public class MajorMatchStrategy implements RecommendationStrategy {
    private String targetMajor;

    public MajorMatchStrategy(String targetMajor) {
        this.targetMajor = targetMajor;
    }

    @Override
    public int calculateScore(BaseApplication application) {
        Student student = application.getStudent();
        // A simple check. This could be expanded to include related majors.
        return student.getMajor() != null && student.getMajor().equalsIgnoreCase(targetMajor) ? 100 : 0;
    }
}