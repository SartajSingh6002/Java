package week6;

public class Car extends Transport {

    @Override
    public String getName() {
        return "Car";
    }

    @Override
    protected String getDescription() {
        return "by car";
    }

    @Override
    protected String getSymbols() {
        return "-------";
    }
}
