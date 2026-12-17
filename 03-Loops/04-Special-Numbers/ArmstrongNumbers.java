// Question: Print Armstrong numbers from 1 to 1000.
//
// Concept and example:
// An Armstrong number equals the sum of its digits raised to the power of the number of digits.
// Example: 153 = 1^3 + 5^3 + 3^3 = 153.

public class ArmstrongNumbers {
    public static void main(String[] args) {
        for (int n = 1; n <= 1000; n++) {
            int original = n;
            // Count the digits of the number.
            int count = 0;
            int i = n;
            while (i != 0) {
                count++;
                i /= 10;
            }
            int sum = 0;
            int j = n;
            while (j != 0) {
                int lastDigit = j%10;
                sum += Math.pow(lastDigit, count);
                j /= 10;
            }
            if (sum == original) {
                System.out.print(n +" ");
            }
        }
    }
}
