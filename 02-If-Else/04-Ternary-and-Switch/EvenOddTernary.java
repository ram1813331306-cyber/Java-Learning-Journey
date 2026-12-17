// Question: Check parity using a ternary operator.
// Example: 4 -> Even

import java.util.Scanner;

public class EvenOddTernary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String result = n % 2 == 0 ? "Even" : "Odd";
        System.out.println(result);
        sc.close();
    }
}
