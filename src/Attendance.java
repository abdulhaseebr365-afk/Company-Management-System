
public class Attendance {

    private int employeeId;
    private String date;
    private String status;

    // Constructor
    public Attendance(int employeeId, String date, String status) {

        this.employeeId = employeeId;
        this.date = date;
        this.status = status;
    }

    // Getter
    public int getEmployeeId() {
        return employeeId;
    }
    public String getStatus() {
        return status;
    }

    // Display Attendance Information
    public void displayAttendance() {

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Date: " + date);
        System.out.println("Status: " + status);
    }
}
