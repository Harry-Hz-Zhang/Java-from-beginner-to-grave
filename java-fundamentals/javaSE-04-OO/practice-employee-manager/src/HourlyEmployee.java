public class HourlyEmployee extends Employee {
    int hourlyRate;  // 小时费率
    int workingHours; // 工时

    public HourlyEmployee() { }
    HourlyEmployee(String name, String department, int hourlyRate, int workingHours) {
        super(name, department);
        this.hourlyRate = hourlyRate;
        this.workingHours = workingHours;
    }
    @Override
    public int getSalary() {
        return this.hourlyRate * this.workingHours;
    }
}
