public class SalariedEmployee extends Employee {
    int monthlySalary;
    int workingDays;

    public SalariedEmployee() { }
    public SalariedEmployee(String name, String department, int hourlyRate, int workingDays) {
        super(name, department);
        this.monthlySalary = hourlyRate;
        this.workingDays = workingDays;
    }

    @Override
    public int getSalary() {
        return monthlySalary * workingDays;
    }
}