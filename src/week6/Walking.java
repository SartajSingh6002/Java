package week6;

public class Walking extends Transport {

    @Override
    public String getName() {
        return "Walking";
    }

    @Override
    protected String getDescription() {
        return "walking";
    }

    @Override
    protected String getSymbols() {
        return ".........";
    }
}
