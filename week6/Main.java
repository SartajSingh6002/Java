package week6;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Navigator navigator = new Navigator();

        System.out.print(navigator.getMenu());
        String input = scanner.nextLine().trim();

        int choice;
        try {
            choice = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Please type a number.");
            return;
        }

        if (!navigator.isValidChoice(choice)) {
            System.out.println("There is no option " + choice + ".");
            return;
        }

        System.out.print("Departure: ");
        String from = scanner.nextLine();

        System.out.print("Destination: ");
        String to = scanner.nextLine();

        navigator.navigate(choice, from, to);
    }
}
