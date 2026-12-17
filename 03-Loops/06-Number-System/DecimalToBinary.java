// Question: Convert decimal 28 to binary.
//
// Concept and example:
// Decimal uses base 10 (digits 0 to 9); binary uses base 2 (digits 0 and 1).
// Convert by repeatedly dividing by 2 and reading the remainders in reverse order.
// Example: decimal 28 = binary 11100.

public class DecimalToBinary {
    public static void main(String[] args) {
        int num = 28;
        int temp = num;
        String binaryNumber = "";
        for (int j = temp; j != 0; j /= 2) {
            // Collect binary digits from right to left.
            int remainder = j%2;
            binaryNumber = remainder + binaryNumber;
        }
        System.out.println(binaryNumber);
    }
}
