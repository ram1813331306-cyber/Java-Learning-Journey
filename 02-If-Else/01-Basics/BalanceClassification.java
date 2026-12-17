// Question: Classify an amount as surplus, shortfall or balanced
// Concept and example: Positive means surplus, negative shortfall and zero balanced.

import java.util.Scanner;

public class BalanceClassification {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int amount = sc.nextInt();

        if (amount > 0) {
            System.out.println("SURPLUS");
        }
        else if (amount < 0) {
            System.out.println("SHORTFALL");
        }
        else {
            System.out.println("BALANCED");
        }

        sc.close();
    }
}
