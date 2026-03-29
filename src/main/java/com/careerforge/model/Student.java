package main.java.com.careerforge.model;
import java.util.List;
import main.java.com.careerforge.builder.Resume;
import main.java.com.careerforge.decorator.BaseApplication;
public class Student extends User{
    private String major;
    private double gpa;
    private int graduationYear;
    private Resume resume;
    private List<BaseApplication> applications;

    public Student(String userId, String firstName, String lastName, String email, String password, 
        String major, double gpa, int graduationYear) {
        super(userId, firstName, lastName, email, password);
        this.major = major;
        this.gpa = gpa;
        this.graduationYear = graduationYear;
    }

    public Student(String userId, String firstName, String lastName, String email, String password) {
        super(userId, firstName, lastName, email, password);
        this.major = "";
        this.gpa = 0.0;
        this.graduationYear = 0;
    }

    //Getters
    public String getMajor() {
        return major;
    }

    public double getGpa() {
        return gpa;
    }

    public int getGraduationYear() {
        return graduationYear;
    }

    public Resume getResume() {
        return resume;
    }

    // Setters
    public void setMajor(String major) {
        this.major = major;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public void setGraduationYear(int graduationYear) {
        this.graduationYear = graduationYear;
    }

    public void setResume(Resume resume) {
        this.resume = resume;
    }

    // add application to Student profile
    public void addApplication(BaseApplication app) {
        applications.add(app);
    }

    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return super.toString() + " | Major: " + major
            + " | GPA: " + gpa + " | Grad: " + graduationYear;
    }

}
