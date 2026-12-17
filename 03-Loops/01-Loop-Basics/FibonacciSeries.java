// Question: Print the first N Fibonacci numbers (1 <= N <= 93).

import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n < 1 || n > 93) return;
        long a = 0, b = 1;
        for (int i = 0; i < n; i++) {
            System.out.println(a);
            if (i == n - 1) break;
            long next = a + b;
            a = b;
            b = next;
        }
    }
}
