package week6;

import java.util.ArrayList;
import java.util.List;

public class Navigator {

    private final List<Transport> transports = new ArrayList<>();

    public Navigator() {
        transports.add(new Car());      // option 1
        transports.add(new Bus());      // option 2
        transports.add(new Walking());  // option 3
    }

    // Builds: Select type (1) Car, (2) Bus, (3) Walking:
    public String getMenu() {
        String menu = "Select type ";
        for (int i = 0; i < transports.size(); i++) {
            if (i > 0) {
                menu += ", ";
            }
            menu += "(" + (i + 1) + ") " + transports.get(i).getName();
        }
        return menu + ": ";
    }

    public boolean isValidChoice(int choice) {
        return choice >= 1 && choice <= transports.size();
    }

    public void navigate(int choice, String from, String to) {
        Transport transport = transports.get(choice - 1); // lists start at 0
        transport.showRoute(from, to);
    }
}
