// Question: Read an integer and check if it is prime using a for loop.

import java.util.Scanner;

public class PrimeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean isPrime = n >= 2;
        // A composite number has a divisor at or below its square root.
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) {
                isPrime = false;
                break;
            }
        }
        System.out.println(isPrime ? "Prime" : "Not prime");
    }
}
