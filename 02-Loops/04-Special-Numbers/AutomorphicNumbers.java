// Question: Print automorphic numbers from 1 to 1000.
//
// Concept and example:
// An automorphic number is a number whose square ends with the number itself.
// Example: 25^2 = 625, which ends in 25.

public class AutomorphicNumbers {
    public static void main(String[] args) {
        for (int num = 1; num <= 1000; num++) {
            int sq = num*num;
            int temp = num;
            // Count the digits of the number.
            int count = 0;
            while (temp != 0) {
                count++;
                temp /= 10;
            }
            // Use a power of ten to extract the ending digits of the square.
            int modulo = (int)Math.pow(10, count);
            if (sq%modulo == num) {
                System.out.println(num);
            }
        }
    }
}
