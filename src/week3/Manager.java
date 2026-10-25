package week3;

public class Manager {
    private String name;
    private double salary;
    private double bonus;

    public Manager(String name, double salary, double bonus) {
        this.name = name;
        this.salary = salary;
        this.bonus = bonus;
    }

    public String getName() {
        return this.name;
    }

    public double calculatePay() {
        return this.salary + this.bonus;
    }
}