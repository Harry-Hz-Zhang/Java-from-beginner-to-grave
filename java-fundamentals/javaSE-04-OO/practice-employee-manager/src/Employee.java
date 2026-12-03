public class Employee {
    String name;
    String department;
    int salary;
    public Employee() { }
    public Employee(String name, String department) {
        this.name = name;
        this.department = department;
    }
    public Employee(String name, String department, int salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getSalary() {
        return salary;
    }
    public void setSalary(int salary) {
        this.salary = salary;
    }
}
