// Question: Print numbers from 1 to 1000 that are both Armstrong and prime.
//
// Concept and example:
// A prime number is an integer greater than 1 with exactly two positive divisors: 1 and itself.
// Example: 7 has only the divisors 1 and 7.
// An Armstrong number equals the sum of its digits raised to the power of the number of digits.
// Example: 153 = 1^3 + 5^3 + 3^3 = 153.
// Example satisfying both conditions: 7.

public class PrimeArmstrongNumbers {
    public static void main(String[] args) {
        for (int i = 1; i <= 1000; i++) {
            // Count the digits of the number.
            int count = 0;
            for (int j = i; j != 0; j /= 10) {
                count++;
            }
            int sum = 0;
            for (int j = i; j != 0; j /= 10) {
                int lastDigit = j%10;
                sum += Math.pow(lastDigit, count);
            }
            if (sum == i) {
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
}
