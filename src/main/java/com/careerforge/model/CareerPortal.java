package main.java.com.careerforge.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import main.java.com.careerforge.decorator.BaseApplication;
import main.java.com.careerforge.factory.JobPosting;
import main.java.com.careerforge.observer.EventManager;

public class CareerPortal {

    private static CareerPortal instance;

    private Map<String, Student> studentMap;
    private Map<String, Employer> employerMap;
    private List<JobPosting> jobPostings;
    private List<BaseApplication> applications;
    private EventManager eventManager;

    private CareerPortal() {
        this.studentMap = new HashMap<>();
        this.employerMap = new HashMap<>();
        this.jobPostings = new ArrayList<>();
        this.applications = new ArrayList<>();

        // Initialize EventManager with the events our system cares about
        this.eventManager = new EventManager(
            "APPLICATION_SUBMITTED",
            "JOB_POSTED",
            "SYSTEM_ALERT"
        );
    }

    public static CareerPortal getInstance() {
        if (instance == null) {
            instance = new CareerPortal();
        }
        return instance;
    }

    public void registerStudent(Student student) {
        studentMap.put(student.getUserId(), student);
    }

    public void registerEmployer(Employer employer) {
        employerMap.put(employer.getUserId(), employer);
    }

    public void addJobPosting(JobPosting job) {
        jobPostings.add(job);
        eventManager.notify("JOB_POSTED", job);
    }

    public void addApplication(BaseApplication application) {
        applications.add(application);
        eventManager.notify("APPLICATION_SUBMITTED", application);
    }

    public List<JobPosting> getJobPostings() {
        return jobPostings;
    }

    public Student getStudentById(String id) {
        return studentMap.get(id);
    }

    // JSON persistence logic will be wired up here in Step 10
    public void saveData() {
        System.out.println("Saving system state to JSON files...");
    }

    public void loadData() {
        System.out.println("Loading system state from JSON files...");
    }
}
