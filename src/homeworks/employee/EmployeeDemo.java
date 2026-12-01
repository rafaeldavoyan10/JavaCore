package homeworks.employee;

import java.util.Scanner;

public class EmployeeDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EmployeeStorage storage = new EmployeeStorage();
        int command;

        do {
            System.out.println("Please input 0 for EXIT");
            System.out.println("Please input 1 for ADD EMPLOYEE");
            System.out.println("Please input 2 for PRINT ALL EMPLOYEES");
            System.out.println("Please input 3 for SEARCH EMPLOYEE BY ID");
            System.out.println("Please input 4 for SEARCH EMPLOYEES BY COMPANY NAME");

            System.out.print("Input: ");
            command = scanner.nextInt();
            switch (command) {
                case 0:
                    System.out.println("Program finished.");
                    break;

                case 1:
                    System.out.println("Please input employee name:");
                    String name = scanner.next();

                    System.out.println("Please input employee surname:");
                    String surname = scanner.next();

                    System.out.println("Please input employee ID:");
                    String employeeID = scanner.next();

                    System.out.println("Please input employee salary:");
                    double salary = scanner.nextDouble();

                    System.out.println("Please input employee company:");
                    String company = scanner.next();

                    System.out.println("Please input employee position:");
                    String position = scanner.next();

                    Employee employee = new Employee(name, surname, employeeID,
                            salary, company, position);

                    storage.add(employee);

                    System.out.println("Employee successfully added!");
                    break;

                case 2:
                    storage.printAll();
                    break;

                case 3:
                    System.out.println("Please input employee ID:");
                    String id = scanner.next();

                    Employee foundEmployee = storage.searchById(id);

                    if (foundEmployee != null) {
                        System.out.println("Employee found:");
                        System.out.println(foundEmployee);
                    } else {
                        System.out.println("Employee with ID " + id + " not found.");
                    }
                    break;

                case 4:
                    System.out.println("Please input company name:");
                    String companyName = scanner.next();

                    storage.searchByCompany(companyName);
                    break;

                default:
                    System.out.println("Invalid command. Please try again.");
            }

        } while (command != 0);

    }
}
