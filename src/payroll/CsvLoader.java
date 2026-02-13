package payroll;

import java.io.File;
import java.util.Scanner;

public class CsvLoader {
    private int count = 0;

    public Employee[] loadEmployees(String fileName) {

        Employee[] employees = new Employee[100];

        try {
            Scanner scanner = new Scanner(new File(fileName));

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();

                if (line.startsWith("id")) { // Skip header
                    continue;
                }

                String[] parts = line.split(",");

                if (parts.length != 5) { // Skip if wrong number of fields
                    continue;
                }

                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                String department = parts[2];

                int salary;
                try {
                    salary = Integer.parseInt(parts[3]);
                } catch (Exception e) {
                    salary = 0;
                }

                boolean fullTime = parts[4].equals("true");

                Employee employee = new Employee(id, name, department, salary, fullTime);
                employees[count] = employee;
                count++;
            }

            scanner.close();

        } catch (Exception e) {
            System.out.println("Error loading file.");
        }

        return employees;
    }

    public int getCount() {
        return count;
    }
}
