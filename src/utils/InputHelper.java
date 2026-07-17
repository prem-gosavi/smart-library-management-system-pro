package utils;

import java.util.Scanner;

public class InputHelper {
    public static int readInt(Scanner sc, String message) {
        while (true) {
            System.out.println(message);

            if (sc.hasNextInt()) {
                int value = sc.nextInt();
                sc.nextLine();
                return value;
            }

            System.out.println("Invalid Input ! Please enter numbers only.");

            // Remove wrong input
            sc.nextLine();
        }
    }
}
