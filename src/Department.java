public class Department {

    private int departmentId;
    private String departmentName;
    private String manager;

    // Constructor
    public Department(int departmentId, String departmentName, String managerName) {

        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.manager = managerName;
    }

    // Getter
    public int getDepartmentId() {
        return departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    // Display Department Informatiom
    public void displayInfo() {

        System.out.println("Department ID: " + departmentId);
        System.out.println("Department Name: " + departmentName);
        System.out.println("ManagerName: " + manager);
    }

}
