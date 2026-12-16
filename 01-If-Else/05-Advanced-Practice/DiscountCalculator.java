// Question: Apply a practice discount of 10% from 1000 and 20% from 5000.
// Example: 5000 -> 4000.0

import java.util.Scanner;

public class DiscountCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double amount = sc.nextDouble();
        if (amount < 0) {
            System.out.println("Invalid amount");
        } else if (amount >= 5000) {
            System.out.println(amount * 0.8);
        } else if (amount >= 1000) {
            System.out.println(amount * 0.9);
        } else {
            System.out.println(amount);
        }
        sc.close();
    }
}
