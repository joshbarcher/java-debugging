package program;

import payroll.EmployeeRepository;
import payroll.ReportService;

public class Main {
    public static void main(String[] args) {

        EmployeeRepository repository = new EmployeeRepository();
        ReportService reportService = new ReportService(repository);

        reportService.printReport();
    }
}
