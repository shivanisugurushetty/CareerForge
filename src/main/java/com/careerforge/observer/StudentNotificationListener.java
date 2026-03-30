package main.java.com.careerforge.observer;

import main.java.com.careerforge.decorator.BaseApplication;
import main.java.com.careerforge.model.Student;

/**
 * A concrete Observer that listens for events relevant to a Student.
 */
public class StudentNotificationListener implements EventListener {
    private Student student;

    public StudentNotificationListener(Student student) {
        this.student = student;
    }

    @Override
    public void update(String eventType, Object data) {
        if (data instanceof BaseApplication && ((BaseApplication) data).getStudent().equals(student)) {
            BaseApplication app = (BaseApplication) data;
            System.out.println("\n--- Notification for Student: " + student.getFirstName() + " ---");
            System.out.println("Your application for '" + app.getJob().getTitle() + "' was updated. New status: " + app.getCurrentState().getStateName());
        }
    }
}