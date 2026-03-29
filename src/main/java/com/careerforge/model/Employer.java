package main.java.com.careerforge.model;

import java.util.ArrayList;
import java.util.List;
import main.java.com.careerforge.factory.JobPosting;

public class Employer extends User{

    private String companyName;
    private List<JobPosting> postedJobs;

    public Employer(String userId, String firstName, String lastName, String email, String password,
                    String companyName) {
        super(userId, firstName, lastName, email, password);
        this.companyName = companyName;
        this.postedJobs = new ArrayList<>();
    }

    public Employer(String userId, String firstName, String lastName, String email, String password) {
        super(userId, firstName, lastName, email, password);
    }

    public String getCompanyName() {
        return companyName;
    }
    
    public List<JobPosting> getPostedJobs() {
        return postedJobs;
    }

    // ---------- Behaviour ----------
    public void postJob(JobPosting job) {
        postedJobs.add(job);
    }

    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return super.toString() + " | Company: " + companyName;
    }

}
