package homeworks.employee;

public class EmployeeStorage {
    private Employee[] employees = new Employee[10];
    private int size = 0;
    public void add(Employee employee) {
        employees[size] = employee;
        size++;
        if (size == employees.length){
            extend();
        }
    }
    private void extend(){
        Employee[] newArray = new Employee[employees.length + 10];
        for (int i = 0; i < employees.length; i++) {
            newArray[i] = employees[i];
        }
        employees = newArray;
    }
    public void printAll() {
        if (size == 0) {
            System.out.println("No employees found.");
            return;
        }

        for (int i = 0; i < size; i++) {
            System.out.println(employees[i]);
        }
    }
    public Employee searchById(String employeeID) {
        for (int i = 0; i < size; i++) {
            if (employees[i].getEmployeeID().equals(employeeID)) {
                return employees[i];
            }
        }

        return null;
    }
    public void searchByCompany(String company) {
        boolean found = false;

        for (int i = 0; i < size; i++) {
            if (employees[i].getCompany().equals(company)) {
                System.out.println(employees[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found for company " + company);
        }
    }
}
