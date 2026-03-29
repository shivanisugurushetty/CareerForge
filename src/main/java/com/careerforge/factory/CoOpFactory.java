package main.java.com.careerforge.factory;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Map;

public class CoOpFactory extends JobPostingfactory{

    /**
     * Creates a CoOpPosting from the provided details map.
     * Required keys : jobId, title, company, location, deadline (yyyy-MM-dd)
     *                  requiredSkills (comma-separated), status, rotationCycle,
     *                 durationMonths
     * @throws RuntimeException if required fields are missing or deadline format is invalid
     */
    @Override
    public JobPosting createPosting(Map<String, String> details) {
        try {
            int jobId           = Integer.parseInt(details.get("jobId"));
            Date deadline       = new SimpleDateFormat("yyyy-MM-dd").parse(details.get("deadline"));
            String rotationCycle = details.getOrDefault("rotationCycle", "6 months");
            int durationMonths  = Integer.parseInt(details.getOrDefault("durationMonths", "6"));

            return new CoOpPosting(
                jobId,
                details.get("title"),
                details.get("company"),
                details.get("location"),
                Arrays.asList(details.getOrDefault("requiredSkills", "").split(",")),
                deadline,
                details.getOrDefault("status", "Open"),
                rotationCycle, durationMonths
            );
        } catch (Exception e) {
            throw new RuntimeException("CoOpFactory: failed to create posting — " + e.getMessage());
        }
    }
}
