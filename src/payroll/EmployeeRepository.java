package payroll;

public class EmployeeRepository {

    private Employee[] employees;
    private int count;

    public EmployeeRepository() {
        CsvLoader loader = new CsvLoader();
        employees = loader.loadEmployees("records/employees.csv");
        count = loader.getCount();
    }

    public Employee[] getAll() {
        return employees;
    }

    public int getCount() {
        return count;
    }
}
