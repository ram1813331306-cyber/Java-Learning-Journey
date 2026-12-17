// Question: Print strong numbers from 1 to 1000.
//
// Concept and example:
// A Strong number equals the sum of the factorials of its digits.
// Example: 145 = 1! + 4! + 5! = 1 + 24 + 120 = 145.
// Factorial means multiplying positive integers up to that number; 0! = 1.

public class StrongNumbers {
    public static void main(String[] args) {
        for (int i = 1; i <= 1000; i++) {
            int sum = 0;
            for (int j = i; j != 0; j /= 10) {
                int lastDigit = j % 10;
                // Calculate the factorial of the current digit.
                int fact = 1;
                for (int k = 1; k <= lastDigit; k++) {
                    fact *= k;
                }
                sum += fact;
            }
            if (sum == i) {
                System.out.println(i);
            }
        }
    }
}
