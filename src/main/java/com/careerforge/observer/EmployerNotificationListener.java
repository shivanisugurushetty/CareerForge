package main.java.com.careerforge.observer;

import main.java.com.careerforge.decorator.BaseApplication;
import main.java.com.careerforge.model.Employer;

/**
 * A concrete Observer that listens for events relevant to an Employer.
 */
public class EmployerNotificationListener implements EventListener {
    private Employer employer;

    public EmployerNotificationListener(Employer employer) {
        this.employer = employer;
    }

    @Override
    public void update(String eventType, Object data) {
        if (data instanceof BaseApplication && ((BaseApplication) data).getJob().getCompany().equalsIgnoreCase(employer.getCompanyName())) {
            BaseApplication app = (BaseApplication) data;
            System.out.println("\n--- Notification for Employer: " + employer.getFirstName() + " (" + employer.getCompanyName() + ") ---");
            System.out.println("A new application was submitted for your job '" + app.getJob().getTitle() + "' by " + app.getStudent().getFirstName() + ".");
        }
    }
}