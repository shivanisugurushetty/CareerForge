package main.java.com.careerforge.model;

public class Admin extends User{

    private String role;

    public Admin(String userId, String firstName, String lastName, String email, String password, String role) {
        super(userId, firstName, lastName, email, password);
        this.role = role;
    }

    public String getRole() {
        return role;
    }

    /**
     * Placeholder — real dashboard logic lives in AdminMenu / CareerPortal.
     * Admin can call this to signal intent; the menu layer handles printing.
     */
    public void viewDashboard() {
        System.out.println("[Admin: " + firstName + " " + lastName + "] Opening dashboard...");
    }

    public void generateReport() {
        System.out.println("[Admin: " + firstName + " " + lastName + "] Generating report...");
    }

    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return super.toString() + " | Admin role: " + role;
    }

    

}
