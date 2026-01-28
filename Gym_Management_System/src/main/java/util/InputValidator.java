package util;

import java.util.Scanner;

public class InputValidator {
    private static Scanner sc = new Scanner(System.in);

    public static int getInt(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextInt()) {
            System.out.println("Please enter a valid number.");
            sc.next();
        }
        return sc.nextInt();
    }

    public static String getString(String prompt) {
        System.out.print(prompt);
        return sc.next();
    }
}
