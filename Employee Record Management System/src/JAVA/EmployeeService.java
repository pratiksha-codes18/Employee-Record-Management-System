package JAVA;
import java.util.Scanner;

public class EmployeeService {

    Scanner sc = new Scanner(System.in);
    EmployeeDatabase dao = new EmployeeDatabase();

    public void addEmployee() {

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();

        Employee e = new Employee(id, name, salary);

        dao.addEmployee(e);
    }

    public void viewEmployees() {
        dao.viewEmployees();
    }
}