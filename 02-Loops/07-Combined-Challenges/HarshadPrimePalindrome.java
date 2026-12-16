// Question: Print Harshad numbers from 1 to 10000 that are also prime and palindromic.
//
// Concept and example:
// A Harshad number is a positive integer divisible by the sum of its digits.
// Example: 18 has digit sum 9, and 18 % 9 = 0.
// A prime number is an integer greater than 1 with exactly two positive divisors: 1 and itself.
// Example: 7 has only the divisors 1 and 7.
// A palindrome number reads the same forwards and backwards.
// Example: 121 reversed is 121.
// Example satisfying all three conditions: 7.

public class HarshadPrimePalindrome {
    public static void main(String[] args) {
        for (int n = 1; n <= 10000; n++) {
            int sum = 0;
            int temp = n;
            while (temp != 0) {
                int lastdigit = temp%10;
                sum += lastdigit;
                temp /= 10;
            }
            if (n%sum == 0) {
                // Reverse the digits to check for a palindrome.
                int rev = 0;
                for (int i = n; i != 0; i /= 10) {
                    int lastDigit = i%10;
                    rev = rev*10+lastDigit;
                }
                if (rev == n) {
                    // Check for divisors to determine primality.
                    boolean isPrime = true;
                    for (int j = 2; j <= Math.sqrt(n); j++) {
                        if (n%j == 0) {
                            isPrime = false;
                            break;
                        }
                    }
                    if (n == 1) {
                        isPrime = false;
                    }
                    if (isPrime) {
                        System.out.print(n + " ");
                    }
                }
            }
        }
    }
}
