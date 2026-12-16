// Question: Print Disarium numbers from 1 to 1000.
//
// Concept and example:
// A Disarium number equals the sum of its digits raised to their positions, counted from left to right starting at 1.
// Example: 135 = 1^1 + 3^2 + 5^3 = 135.

public class DisariumNumbers {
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
                count--;
                j /= 10;
            }
            if (sum == original) {
                System.out.print(n +" ");
            }
        }
    }
}
