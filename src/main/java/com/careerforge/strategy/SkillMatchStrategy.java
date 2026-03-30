package main.java.com.careerforge.strategy;

import main.java.com.careerforge.builder.Resume;
import main.java.com.careerforge.decorator.BaseApplication;
import main.java.com.careerforge.factory.JobPosting;

/**
 * A concrete strategy that calculates a match score based on the number
 * of matching skills between the resume and the job requirements.
 */
public class SkillMatchStrategy implements RecommendationStrategy {

    @Override
    public int calculateScore(BaseApplication application) {
        Resume resume = application.getResume();
        JobPosting job = application.getJob();

        if (resume == null || resume.getSkills().isEmpty() || job.getRequiredSkills() == null || job.getRequiredSkills().isEmpty()) {
            return 0;
        }

        long matchCount = resume.getSkills().stream()
                .filter(skill -> job.getRequiredSkills().stream().anyMatch(req -> req.trim().equalsIgnoreCase(skill.trim())))
                .count();

        return (int) (((double) matchCount / job.getRequiredSkills().size()) * 100);
    }
}