package week6;

public abstract class Transport {
    public abstract String getName();
    protected abstract String getDescription();
    protected abstract String getSymbols();

    public void showRoute(String from, String to) {
        System.out.println("Route from " + from + " to " + to + " "
                + getDescription() + ": " + getSymbols());
    }
}
