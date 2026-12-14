// Question: Take two integers as input and print them.
// Concept: Scanner reads input from the user.

import java.util.Scanner;

public class UserInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println(a);
        System.out.println(b);
        sc.close();
    }
}

// Sample output (input: 10 20):
// Enter two numbers: 10
// 20
