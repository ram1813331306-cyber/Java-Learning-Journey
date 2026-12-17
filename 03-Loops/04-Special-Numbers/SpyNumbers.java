// Question: Print numbers from 1 to 1000 whose digit sum equals their digit product.
//
// Concept and example:
// A Spy number has an equal digit sum and digit product.
// Example: 123 has sum 1 + 2 + 3 = 6 and product 1 * 2 * 3 = 6.

public class SpyNumbers {
    public static void main(String[] args) {
        for (int i = 1; i <= 1000; i++) {
            int sum = 0;
            // Multiply the digits and compare with their sum.
            int product = 1;
            int temp = i;
            while (temp != 0) {
                int ld = temp%10;
                sum += ld;
                product *= ld;
                temp /= 10;
            }
            if (sum == product) {
                System.out.print(i+" ");
            }
        }
    }
}
