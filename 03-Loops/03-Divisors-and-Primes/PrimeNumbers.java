// Question: Print prime numbers from 1 to 1000.
//
// Concept and example:
// A prime number is an integer greater than 1 with exactly two positive divisors: 1 and itself.
// Example: 7 has only the divisors 1 and 7.

public class PrimeNumbers {
    public static void main(String[] args) {
        for (int i = 1; i <= 1000; i++) {
            // Check for divisors to determine primality.
            boolean isPrime = true;
            for (int j = 2; j <= Math.sqrt(i); j++) {
                if (i%j == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (i == 1) {
                isPrime = false;
            }
            if (isPrime) {
                System.out.print(i + " ");
            }
        }
    }
}
