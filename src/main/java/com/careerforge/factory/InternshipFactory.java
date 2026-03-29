package main.java.com.careerforge.factory;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Map;

public class InternshipFactory extends JobPostingfactory{

    /**
     * Creates a FullTimePosting from the provided details map.
     * Required keys : jobId, title, company, location, deadline (yyyy-MM-dd)
     *                  requiredSkills (comma-separated), status, salaryMin,
     *                 salaryMax, hasBenefits, signingBonus
     * @throws RuntimeException if required fields are missing, deadline format is invalid,
     *                          or salaryMin is greater than salaryMax
     */
    @Override
    public JobPosting createPosting(Map<String, String> details) {
        try {
            int jobId          = Integer.parseInt(details.get("jobId"));
            Date deadline      = new SimpleDateFormat("yyyy-MM-dd").parse(details.get("deadline"));
            String duration    = details.getOrDefault("duration", "3 months");
            double stipend     = Double.parseDouble(details.getOrDefault("stipend", "0"));
            boolean acadCredit = Boolean.parseBoolean(details.getOrDefault("academicCredit", "false"));

            return new InternshipPosting(
                jobId,
                details.get("title"),
                details.get("company"),
                details.get("location"),
                Arrays.asList(details.getOrDefault("requiredSkills", "").split(",")),
                deadline,
                details.getOrDefault("status", "Open"),
                duration, stipend, acadCredit
            );
        } catch (Exception e) {
            throw new RuntimeException("InternshipFactory: failed to create posting — " + e.getMessage());
        }
    }

}
