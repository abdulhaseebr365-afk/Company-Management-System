
public class Salary {

    private int employeeId;
    private double basicSalary;
    private double allowance;
    private double deduction;

    // Constructor
    public Salary(int employeeId, double basicSalary,
                  double allowance, double deduction) {

        this.employeeId = employeeId;
        this.basicSalary = basicSalary;
        this.allowance = allowance;
        this.deduction = deduction;
    }

    // Getter
    public int getEmployeeId() {
        return employeeId;
    }

    // Calculate Net Salary
    public double calculateNetSalary() {
        return basicSalary + allowance - deduction;
    }

    // Display Salary Information
    public void displaySalary() {

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Allowance: " + allowance);
        System.out.println("Deduction: " + deduction);
        System.out.println("Net Salary: " + calculateNetSalary());
    }
}

