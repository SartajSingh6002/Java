package week3;

public class ContractWorker {
    private String name;
    private double ratePerHour;    // the agreed commission per hour
    private double hoursWorked;

    public ContractWorker(String name, double ratePerHour, double hoursWorked) {
        this.name = name;
        this.ratePerHour = ratePerHour;
        this.hoursWorked = hoursWorked;
    }

    public String getName() {
        return this.name;
    }

    public double calculatePay() {
        return this.hoursWorked * this.ratePerHour;
    }
}