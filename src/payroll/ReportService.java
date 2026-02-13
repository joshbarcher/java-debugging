package payroll;

public class ReportService {

    private EmployeeRepository repository;

    public ReportService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public void printReport() {
        Employee[] employees = repository.getAll();
        int count = repository.getCount();

        int totalSalary = calculateTotalSalary(employees, count);
        int averageSalary = totalSalary / count;
        int fullTimeCount = countFullTime(employees, count);

        System.out.println("---- Salary Report ----");
        System.out.println("Employees Loaded: " + count);
        System.out.println("Total Salary: $" + totalSalary);
        System.out.println("Average Salary: $" + averageSalary);
        System.out.println("Full-Time Employees: " + fullTimeCount);
    }

    private int calculateTotalSalary(Employee[] employees, int count) {
        int total = 0;

        for (int i = 0; i < count - 1; i++) {
            total += employees[i].getSalary();
        }

        return total;
    }

    private int countFullTime(Employee[] employees, int count) {
        int total = 0;

        for (int i = 0; i < count; i++) {
            if (employees[i].isFullTime()) {
                total++;
            }
        }

        return total;
    }
}

