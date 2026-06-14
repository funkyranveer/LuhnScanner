package me.funky;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        String number = input.nextLine();

        if (check(number)) {
            System.out.println("Valid Integer");
        } else {
            System.out.println("Invalid Integer");
        }

        input.close();

    }

    /**
     * Checks whether a given number is valid according to the Luhn algorithm.
     * The method processes the digits from right to left, doubling every
     * second digit and subtracting 9 from any doubled value greater than 9.
     * If the total sum of the processed digits is divisible by 10, the
     * number is considered valid.
     *
     * @param number the number to validate, represented as a String
     * @return true if the number passes the Luhn check, false otherwise
     */

    public static boolean check(String number) {
        int sum = 0;
        boolean alternate = false;

        for (int i = number.length() - 1; i >= 0; i--) {
            int digit = Character.getNumericValue(number.charAt(i));

            if (alternate) {
                digit = digit * 2;

                if (digit > 9) {
                    digit = digit - 9;
                }
            }

            sum += digit;
            alternate = !alternate;
        }

        return sum % 10 == 0;
    }

}