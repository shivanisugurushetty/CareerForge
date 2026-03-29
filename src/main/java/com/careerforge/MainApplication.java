package main.java.com.careerforge;

import java.util.HashMap;
import java.util.Map;
import main.java.com.careerforge.builder.*;
import main.java.com.careerforge.factory.InternshipFactory;
import main.java.com.careerforge.factory.JobPosting;
import main.java.com.careerforge.model.Employer;
import main.java.com.careerforge.model.Student;

public class MainApplication {
    public static void main(String[] args) {

        // Resume Builder
        Student student = new Student("st1", "John","Doe",  "j@northeastern.edu", 
        "password", "Computer", 4.00, 2026);

        Resume resume = new ResumeBuilder()
            .setEducation(new Education("Northeastern University", "MS Software Engineering", 4.00))
            .addSkill("Java")
            .addSkill("React")
            .addSkill("AWS")
            .addExperience(new Experience("Company1", "SWE", "2 years", "SDE "))
            .addExperience(new Experience("Company2", "SWE", "2 years", "SDE "))
            .addProject(new Project("CareerForge", "Java", "Career services platform"))
            .addCertification("AWS")
            .build();

        student.setResume(resume);
        System.out.println(resume);

        // Job Posting
        Employer admin = new Employer("admin1", "Admin", "One", "admin@gmail.com", "Admin123", "Company1");
        
        // Date deadline = new SimpleDateFormat("yyyy-MM-dd").parse("2026-05-01");
        Map<String, String> details = new HashMap<>();
        details.put("jobId", "1");
        details.put("title", "Software Engineer Intern");
        details.put("company", "Google");
        details.put("location", "Boston");
        details.put("requiredSkills", "Java,Spring,React");
        details.put("deadline", "2026-05-01");
        details.put("stipend", "2000");
        JobPosting job = new InternshipFactory().createPosting(
            details
        );

        admin.postJob(job);

        for (JobPosting job1 : admin.getPostedJobs()) {
            job.display();
        }
        
    }
}
