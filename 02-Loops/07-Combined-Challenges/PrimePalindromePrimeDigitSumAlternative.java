// Question: Print prime palindromes from 1 to 1000 whose digit sum is prime (alternative approach).
//
// Concept and example:
// A prime number is an integer greater than 1 with exactly two positive divisors: 1 and itself.
// Example: 7 has only the divisors 1 and 7.
// A palindrome number reads the same forwards and backwards.
// Example: 121 reversed is 121.
// The digit sum is the sum of all digits; it must also be prime.
// Example satisfying all conditions: 131 is prime and palindromic; 1 + 3 + 1 = 5 is prime.

public class PrimePalindromePrimeDigitSumAlternative {
    public static void main(String[] args) {
        for (int i = 1; i <= 1000; i++) {
            // Reverse the digits to check for a palindrome.
            int rev = 0;
            for (int j = i; j != 0; j /= 10) {
                int ld = j%10;
                rev = rev*10+ld;
            }
            if (rev == i) {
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
                    int sum = 0;
                    for (int j = i; j != 0; j /= 10) {
                        int ld = j%10;
                        sum += ld;
                    }
                    // Check for divisors to determine primality.
                    boolean sumPrime = true;
                    for (int j = 2; j <= Math.sqrt(sum); j++) {
                        if (sum%j == 0) {
                            sumPrime = false;
                            break;
                        }
                    }
                    if (sum >= 2 && sumPrime) {
                        System.out.print(i+ " ");
                    }
                }
            }
        }
    }
}
