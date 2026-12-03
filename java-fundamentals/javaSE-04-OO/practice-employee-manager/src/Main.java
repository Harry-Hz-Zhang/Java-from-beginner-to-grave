public class Main {
    public static void main(String[] args) {
        Employee employee = new HourlyEmployee("harry", "A", 1, 1);
        System.out.println(employee.name);

        if (employee instanceof HourlyEmployee e) {
            System.out.println(e.getSalary());
        }
    }
}
