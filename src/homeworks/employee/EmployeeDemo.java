
package homeworks.employee;

import java.util.Scanner;

public class EmployeeDemo {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        CompanyStorage companyStorage = new CompanyStorage();
        EmployeeStorage employeeStorage = new EmployeeStorage();

        int command;

        do {
            System.out.println("\n========== EMPLOYEE MANAGEMENT ==========");
            System.out.println("0 - EXIT");
            System.out.println("1 - ADD EMPLOYEE");
            System.out.println("2 - PRINT ALL EMPLOYEES");
            System.out.println("3 - SEARCH EMPLOYEE BY ID");
            System.out.println("4 - SEARCH EMPLOYEES BY COMPANY NAME");
            System.out.println("5 - ADD COMPANY");
            System.out.println("6 - PRINT ALL COMPANIES");
            System.out.println("7 - SEARCH COMPANY BY ID");
            System.out.println("8 - PRINT EMPLOYEES BY COMPANY ID");
            System.out.println("9 - CHANGE EMPLOYEE COMPANY");
            System.out.println("10 - PRINT EMPLOYEE COMPANY");
            System.out.println("=========================================");

            System.out.print("Choose command: ");
            command = scanner.nextInt();
            scanner.nextLine();

            switch (command) {

                case 0: {
                    System.out.println("Goodbye!");
                    break;
                }

                case 1: {
                    System.out.print("Enter employee name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter employee surname: ");
                    String surname = scanner.nextLine();

                    System.out.print("Enter employee ID: ");
                    String employeeID = scanner.nextLine();

                    System.out.print("Enter salary: ");
                    double salary = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.print("Enter position: ");
                    String position = scanner.nextLine();

                    System.out.print("Enter company ID: ");
                    String companyId = scanner.nextLine();

                    Company foundCompany = companyStorage.getById(companyId);

                    if (foundCompany == null) {
                        System.out.println("Company not found!");
                    } else {
                        Employee employee = new Employee(
                                name, surname, employeeID,
                                salary, foundCompany, position
                        );

                        employeeStorage.add(employee);
                    }

                    break;
                }

                case 2: {
                    employeeStorage.printAll();
                    break;
                }

                case 3: {
                    System.out.print("Enter employee ID: ");
                    String id = scanner.nextLine();

                    Employee employee = employeeStorage.getById(id);

                    if (employee == null) {
                        System.out.println("Employee not found!");
                    } else {
                        System.out.println(employee);
                    }

                    break;
                }

                case 4: {
                    System.out.print("Enter company name: ");
                    String name = scanner.nextLine();

                    employeeStorage.printByCompanyName(name);
                    break;
                }

                case 5: {
                    System.out.print("Enter company ID: ");
                    String companyId = scanner.nextLine();

                    System.out.print("Enter company name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter industry: ");
                    String industry = scanner.nextLine();

                    System.out.print("Enter country: ");
                    String country = scanner.nextLine();

                    Company company = new Company(
                            companyId, name, industry, country
                    );

                    companyStorage.add(company);
                    break;
                }

                case 6: {
                    companyStorage.printAll();
                    break;
                }

                case 7: {
                    System.out.print("Enter company ID: ");
                    String id = scanner.nextLine();

                    Company company = companyStorage.getById(id);

                    if (company == null) {
                        System.out.println("Company not found!");
                    } else {
                        System.out.println(company);
                    }

                    break;
                }

                case 8: {
                    System.out.print("Enter company ID: ");
                    String id = scanner.nextLine();

                    employeeStorage.printByCompanyId(id);
                    break;
                }

                case 9: {
                    System.out.print("Enter employee ID: ");
                    String employeeId = scanner.nextLine();

                    Employee employee = employeeStorage.getById(employeeId);

                    if (employee == null) {
                        System.out.println("Employee not found!");
                    } else {
                        System.out.print("Enter new company ID: ");
                        String companyId = scanner.nextLine();

                        Company newCompany = companyStorage.getById(companyId);

                        if (newCompany == null) {
                            System.out.println("Company not found!");
                        } else {
                            employee.setCompany(newCompany);
                            System.out.println("Company changed successfully!");
                        }
                    }

                    break;
                }

                case 10: {
                    System.out.print("Enter employee ID: ");
                    String employeeId = scanner.nextLine();

                    Employee employee = employeeStorage.getById(employeeId);

                    if (employee == null) {
                        System.out.println("Employee not found!");
                    } else {
                        System.out.println(employee.getCompany());
                    }

                    break;
                }

                default: {
                    System.out.println("Invalid command!");
                }
            }

        } while (command != 0);

        scanner.close();
    }
}
