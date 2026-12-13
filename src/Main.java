
import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<Employee> employees = new ArrayList<>();
        ArrayList<Department> departments = new ArrayList<>();
        ArrayList<Salary> salaries = new ArrayList<>();
        ArrayList<Attendance> attendanceRecords = new ArrayList<>();

        Admin admin = new Admin();

        System.out.println("==============================");
        System.out.println("   COMPANY MANAGEMENT SYSTEM");
        System.out.println("==============================");

        System.out.println("\nADMIN LOGIN");

        System.out.print("Enter Username: ");
        String username = input.nextLine();

        System.out.print("Enter Password: ");
        String password = input.nextLine();

        if (admin.login(username, password)) {

            System.out.println("\nLogin Successful!");

            int choice;

            do {

                System.out.println("\n========== MAIN MENU ==========");
                System.out.println("1. Employee Management");
                System.out.println("2. Department Management");
                System.out.println("3. Salary Management");
                System.out.println("4. Attendance Management");
                System.out.println("5. Reports");
                System.out.println("6. Logout");
                System.out.println("===============================");

                System.out.print("Enter your choice: ");
                choice = input.nextInt();

                switch (choice) {

                    // EMPLOYEE MANAGEMENT
                    case 1:

                        int empChoice;

                        do {

                            System.out.println("\n===== EMPLOYEE MANAGEMENT =====");
                            System.out.println("1. Add Employee");
                            System.out.println("2. View All Employees");
                            System.out.println("3. Back to Main Menu");

                            System.out.print("Enter your choice: ");
                            empChoice = input.nextInt();

                            switch (empChoice) {

                                // ADD EMPLOYEE
                                case 1:

                                    System.out.print("Enter Employee ID: ");
                                    int id = input.nextInt();
                                    input.nextLine();

                                    System.out.print("Enter Name: ");
                                    String name = input.nextLine();

                                    System.out.print("Enter Age: ");
                                    int age = input.nextInt();
                                    input.nextLine();

                                    System.out.print("Enter Gender: ");
                                    String gender = input.nextLine();

                                    System.out.print("Enter Contact: ");
                                    String contact = input.nextLine();

                                    System.out.print("Enter Department: ");
                                    String department = input.nextLine();

                                    System.out.print("Enter Designation: ");
                                    String designation = input.nextLine();

                                    Employee emp = new Employee(
                                            id, name, age, gender,
                                            contact, department, designation
                                    );

                                    employees.add(emp);

                                    System.out.println(
                                            "Employee Added Successfully!"
                                    );

                                    break;

                                // VIEW ALL EMPLOYEES
                                case 2:

                                    if (employees.isEmpty()) {

                                        System.out.println("No Employees Found!");

                                    } else {

                                        for (Employee employee : employees) {

                                            System.out.println(
                                                    "\n----------------------"
                                            );

                                            employee.displayInfo();
                                        }
                                    }

                                    break;

                                // BACK TO MAIN MENU
                                case 3:

                                    System.out.println(
                                            "Returning to Main Menu..."
                                    );

                                    break;

                                default:

                                    System.out.println("Invalid Choice!");

                            }

                        } while (empChoice != 3);

                        break;


                    case 2: {

                        int deptChoice;

                        do {

                            System.out.println("\n===== DEPARTMENT MANAGEMENT =====");
                            System.out.println("1. Add Department");
                            System.out.println("2. View All Departments");
                            System.out.println("3. Search Department");
                            System.out.println("4. Back to Main Menu");

                            System.out.print("Enter your choice: ");
                            deptChoice = input.nextInt();
                            input.nextLine();

                            switch (deptChoice) {

                                case 1: {

                                    System.out.print("Enter Department ID: ");
                                    int deptId = input.nextInt();
                                    input.nextLine();

                                    System.out.print("Enter Department Name: ");
                                    String deptName = input.nextLine();

                                    System.out.print("Enter Manager Name: ");
                                    String manager = input.nextLine();

                                    Department dept = new Department(
                                            deptId, deptName, manager
                                    );

                                    departments.add(dept);

                                    System.out.println("Department Added Successfully!");

                                    break;
                                }

                                case 2:

                                    if (departments.isEmpty()) {

                                        System.out.println("No Departments Found!");

                                    } else {

                                        for (Department dept : departments) {

                                            System.out.println("\n----------------------");
                                            dept.displayInfo();
                                        }
                                    }

                                    break;

                                case 3: {

                                    System.out.print("Enter Department ID to search: ");
                                    int searchId = input.nextInt();

                                    boolean found = false;

                                    for (Department dept : departments) {

                                        if (dept.getDepartmentId() == searchId) {

                                            dept.displayInfo();
                                            found = true;
                                            break;
                                        }
                                    }

                                    if (!found) {
                                        System.out.println("Department Not Found!");
                                    }

                                    break;
                                }

                                case 4:

                                    System.out.println("Returning to Main Menu...");
                                    break;

                                default:

                                    System.out.println("Invalid Choice!");

                            }

                        } while (deptChoice != 4);

                        break;
                    }



                    case 3: {

                        int salaryChoice;

                        do {

                            System.out.println("\n===== SALARY MANAGEMENT =====");
                            System.out.println("1. Add Salary");
                            System.out.println("2. View Employee Salary");
                            System.out.println("3. Back to Main Menu");

                            System.out.print("Enter your choice: ");
                            salaryChoice = input.nextInt();

                            switch (salaryChoice) {

                                case 1: {

                                    System.out.print("Enter Employee ID: ");
                                    int empId = input.nextInt();

                                    boolean employeeExists = false;
                                    boolean salaryExists = false;

                                    for (Employee employee : employees) {

                                        if (employee.getId() == empId) {
                                            employeeExists = true;
                                            break;
                                        }
                                    }

                                    for (Salary salary : salaries) {

                                        if (salary.getEmployeeId() == empId) {
                                            salaryExists = true;
                                            break;
                                        }
                                    }

                                    if (!employeeExists) {

                                        System.out.println("Employee Not Found!");

                                    } else if (salaryExists) {

                                        System.out.println("Salary Already Assigned!");

                                    } else {

                                        System.out.print("Enter Basic Salary: ");
                                        double basic = input.nextDouble();

                                        System.out.print("Enter Allowance: ");
                                        double allowance = input.nextDouble();

                                        System.out.print("Enter Deduction: ");
                                        double deduction = input.nextDouble();

                                        Salary salary = new Salary(
                                                empId, basic, allowance, deduction
                                        );

                                        salaries.add(salary);

                                        System.out.println("Salary Added Successfully!");
                                    }

                                    break;
                                }

                                case 2: {

                                    System.out.print("Enter Employee ID: ");
                                    int searchId = input.nextInt();

                                    boolean found = false;

                                    for (Salary salary : salaries) {

                                        if (salary.getEmployeeId() == searchId) {

                                            salary.displaySalary();
                                            found = true;
                                            break;
                                        }
                                    }

                                    if (!found) {
                                        System.out.println("Salary Record Not Found!");
                                    }

                                    break;
                                }

                                case 3:

                                    System.out.println("Returning to Main Menu...");
                                    break;

                                default:

                                    System.out.println("Invalid Choice!");

                            }

                        } while (salaryChoice != 3);

                        break;
                    }



                    case 4: {

                        int attendanceChoice;

                        do {

                            System.out.println("\n===== ATTENDANCE MANAGEMENT =====");
                            System.out.println("1. Mark Attendance");
                            System.out.println("2. View Employee Attendance");
                            System.out.println("3. Back to Main Menu");

                            System.out.print("Enter your choice: ");
                            attendanceChoice = input.nextInt();
                            input.nextLine();

                            switch (attendanceChoice) {

                                case 1: {

                                    System.out.print("Enter Employee ID: ");
                                    int empId = input.nextInt();
                                    input.nextLine();

                                    boolean employeeExists = false;

                                    for (Employee employee : employees) {

                                        if (employee.getId() == empId) {
                                            employeeExists = true;
                                            break;
                                        }
                                    }

                                    if (!employeeExists) {

                                        System.out.println("Employee Not Found!");

                                    } else {

                                        System.out.print("Enter Date (DD-MM-YYYY): ");
                                        String date = input.nextLine();

                                        System.out.print("Enter Status (Present/Absent): ");
                                        String status = input.nextLine();

                                        if (status.equalsIgnoreCase("Present") ||
                                                status.equalsIgnoreCase("Absent")) {

                                            Attendance record = new Attendance(
                                                    empId, date, status
                                            );

                                            attendanceRecords.add(record);

                                            System.out.println("Attendance Marked Successfully!");

                                        } else {

                                            System.out.println("Invalid Attendance Status!");
                                        }
                                    }

                                    break;
                                }

                                case 2: {

                                    System.out.print("Enter Employee ID: ");
                                    int searchId = input.nextInt();

                                    boolean found = false;

                                    for (Attendance record : attendanceRecords) {

                                        if (record.getEmployeeId() == searchId) {

                                            record.displayAttendance();
                                            System.out.println("----------------------");
                                            found = true;
                                        }
                                    }

                                    if (!found) {
                                        System.out.println("No Attendance Records Found!");
                                    }

                                    break;
                                }

                                case 3:

                                    System.out.println("Returning to Main Menu...");
                                    break;

                                default:

                                    System.out.println("Invalid Choice!");
                            }

                        } while (attendanceChoice != 3);

                        break;
                    }



                    case 5: {

                        int reportChoice;

                        do {

                            System.out.println("\n========== REPORTS ==========");
                            System.out.println("1. Total Employees");
                            System.out.println("2. Total Departments");
                            System.out.println("3. Total Salary Records");
                            System.out.println("4. Attendance Summary");
                            System.out.println("5. Back to Main Menu");

                            System.out.print("Enter your choice: ");
                            reportChoice = input.nextInt();

                            switch (reportChoice) {

                                case 1:

                                    System.out.println("Total Employees: "
                                            + employees.size());

                                    break;

                                case 2:

                                    System.out.println("Total Departments: "
                                            + departments.size());

                                    break;

                                case 3:

                                    System.out.println("Total Salary Records: "
                                            + salaries.size());

                                    break;

                                case 4: {

                                    int present = 0;
                                    int absent = 0;

                                    for (Attendance record : attendanceRecords) {

                                        if (record.getStatus().equalsIgnoreCase("Present")) {
                                            present++;
                                        } else if (record.getStatus().equalsIgnoreCase("Absent")) {
                                            absent++;
                                        }
                                    }

                                    System.out.println("Present Records: " + present);
                                    System.out.println("Absent Records: " + absent);
                                    System.out.println("Total Attendance Records: "
                                            + attendanceRecords.size());

                                    break;
                                }

                                case 5:

                                    System.out.println("Returning to Main Menu...");
                                    break;

                                default:

                                    System.out.println("Invalid Choice!");

                            }

                        } while (reportChoice != 5);

                        break;
                    }

                    // LOGOUT
                    case 6:

                        System.out.println("Logging out...");

                        break;

                    default:

                        System.out.println("Invalid Choice!");

                }

            } while (choice != 6);

        } else {

            System.out.println("\nInvalid Username or Password!");

        }

        input.close();

    }

}

