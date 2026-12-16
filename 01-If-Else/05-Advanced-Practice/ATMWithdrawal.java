// Question: Simulate withdrawal with balance and amount checks.
// Example: 1000 300 -> 700

import java.util.Scanner;

public class ATMWithdrawal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int balance = sc.nextInt();
        int amount = sc.nextInt();
        if (balance < 0 || amount <= 0) {
            System.out.println("Invalid amount or balance");
        } else if (amount % 100 != 0) {
            System.out.println("Enter a multiple of 100");
        } else if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            System.out.println(balance - amount);
        }
        sc.close();
    }
}
