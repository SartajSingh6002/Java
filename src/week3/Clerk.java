package week3;

public class Clerk {
    private String name;
    private double salary;
    private double overtimeRate;     // payment per overtime hour, different for each clerk
    private double overtimeHours;    // stays 0 if no overtime was worked

    public Clerk(String name, double salary, double overtimeRate) {
        this.name = name;
        this.salary = salary;
        this.overtimeRate = overtimeRate;
        this.overtimeHours = 0;
    }

    public String getName() {
        return this.name;
    }

    public void setOvertimeHours(double hours) {
        if (hours >= 0) {
            this.overtimeHours = hours;
        } else {
            System.out.println("Invalid hours");
        }
    }

    public double calculatePay() {
        if (this.overtimeHours > 0) {
            return this.salary + this.overtimeHours * this.overtimeRate;
        }
        return this.salary;
    }
}
