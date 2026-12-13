package homeworks.employee;

public class EmployeeStorage {
    private Employee[] employees = new Employee[10];
    private int size = 0;
    public void add(Employee employee) {
        if (getById(employee.getEmployeeID()) != null) {
            System.out.println("Employee already exists!");
            return;
        }

        if (size == employees.length) {
            extend();
        }

        employees[size++] = employee;
    }
    private void extend() {
        Employee[] newEmployees = new Employee[employees.length + 10];

        for (int i = 0; i < employees.length; i++) {
            newEmployees[i] = employees[i];
        }

        employees = newEmployees;
    }
    public void printAll() {
        for (int i = 0; i < size; i++) {
            System.out.println(employees[i]);
        }
    }
    public Employee getById(String id) {
        for (int i = 0; i < size; i++) {
            if (employees[i].getEmployeeID().equals(id)) {
                return employees[i];
            }
        }

        return null;
    }
    public void printByCompanyName(String name) {
        for (int i = 0; i < size; i++) {
            if (employees[i].getCompany().getName().equals(name)) {
                System.out.println(employees[i]);
            }
        }
    }
    public void printByCompanyId(String id) {
        for (int i = 0; i < size; i++) {
            if (employees[i].getCompany().getCompanyId().equals(id)) {
                System.out.println(employees[i]);
            }
        }
    }

}
