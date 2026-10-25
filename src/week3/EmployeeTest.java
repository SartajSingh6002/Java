package week3;

public class EmployeeTest {
    public static void main(String[] args) {
        Manager m = new Manager("Alice", 3000, 500);
        Clerk c = new Clerk("Bob", 2000, 15);
        c.setOvertimeHours(10);
        ContractWorker w = new ContractWorker("Carl", 20, 80);

        System.out.println(m.getName() + " earns " + m.calculatePay());
        System.out.println(c.getName() + " earns " + c.calculatePay());
        System.out.println(w.getName() + " earns " + w.calculatePay());
    }
}