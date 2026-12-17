// Question: Print a message only when the number is positive.
// Example: 5 -> Positive

import java.util.Scanner;

public class SimpleIf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n > 0) {
            System.out.println("Positive");
        }
        sc.close();
    }
}
