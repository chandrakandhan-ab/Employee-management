package in.kce.main;

import java.util.Scanner;
import in.kce.service.EmployeeService;

public class TestEmployee {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Employee Management");
        System.out.println("1. Store Employee");

        int option = sc.nextInt();

        EmployeeService employeeService = new EmployeeService();

        switch(option) {

        case 1:

            System.out.print("Enter Employee Id : ");
            int empId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Employee Name : ");
            String empName = sc.nextLine();

            System.out.print("Enter Designation : ");
            String desig = sc.nextLine();

            boolean result =
                    employeeService.saveEmployee(empId, empName, desig);

            if(result)
                System.out.println("Employee Stored Successfully");
            else
                System.out.println("Employee Not Stored");

            break;

        default:
            System.out.println("Invalid Option");
        }

        sc.close();
    }
}