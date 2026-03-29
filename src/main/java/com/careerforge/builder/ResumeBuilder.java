package main.java.com.careerforge.builder;

public class ResumeBuilder {
    private Resume resume;

    public ResumeBuilder() {
        this.resume = new Resume();
    }

    public ResumeBuilder setEducation(Education education) {
        resume.setEducation(education);
        return this;
    }

    public ResumeBuilder addSkill(String skill) {
        resume.addSkill(skill);
        return this;
    }

    public ResumeBuilder addExperience(Experience experience) {
        resume.addExperience(experience);
        return this;
    }

    public ResumeBuilder addProject(Project project) {
        resume.addProject(project);
        return this;
    }

    public ResumeBuilder addCertification(String certification) {
        resume.addCertification(certification);
        return this;
    }

    // USAGE: 
    // Resume resume = new ResumeBuilder()
    //     .setEducation(new Education("Northeastern University", "MS Software Engineering", 4.00))
    //     .addSkill("Java")
    //     .addExperience(new Experience("Company1", "SWE", "2 years", "SDE "))
    //     .addProject(new Project("CareerForge", "Java", "Career services platform"))
    //     .addCertification("AWS")
    //     .build();

    public Resume build() {
        return resume;
    }
}
