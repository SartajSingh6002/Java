package week6;

public class Bus extends Transport {

    @Override
    public String getName() {
        return "Bus";
    }

    @Override
    protected String getDescription() {
        return "by bus";
    }

    @Override
    protected String getSymbols() {
        return "#######";
    }
}
