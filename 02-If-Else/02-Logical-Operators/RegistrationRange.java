// Question: Check whether a registration number is within a range
// Concept and example: An inclusive interval includes both endpoints; example: 5 is in [1,10].

import java.util.Scanner;

public class RegistrationRange {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int registrationNumber = sc.nextInt();
        int lowerLimit = sc.nextInt();
        int upperLimit = sc.nextInt();

        if (registrationNumber >= lowerLimit &&
            registrationNumber <= upperLimit) {

            System.out.println("ELIGIBLE");

        }
        else if (registrationNumber < lowerLimit) {

            System.out.println("BELOW_RANGE");

        }
        else {

            System.out.println("ABOVE_RANGE");
        }

        sc.close();
    }
}
