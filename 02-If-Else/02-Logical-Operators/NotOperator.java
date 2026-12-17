// Question: Use NOT to check whether a number is nonzero.
// Example: 3 -> Nonzero

import java.util.Scanner;

public class NotOperator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (!(n == 0)) {
            System.out.println("Nonzero");
        } else {
            System.out.println("Zero");
        }
        sc.close();
    }
}
