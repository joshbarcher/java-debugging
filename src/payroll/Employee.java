package payroll;

public class Employee {

    private int id;
    private String name;
    private String department;
    private int salary;
    private boolean fullTime;

    public Employee(int id, String name, String department, int salary, boolean fullTime) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.fullTime = fullTime;
    }

    public int getSalary() {
        return salary;
    }

    public boolean isFullTime() {
        return fullTime;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - $" + salary;
    }
}
