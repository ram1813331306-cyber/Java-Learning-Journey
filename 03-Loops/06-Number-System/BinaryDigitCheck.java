// Question: Check whether a number contains only binary digits.
//
// Concept and example:
// Binary is a base-2 number system using only digits 0 and 1.
// Example: 1011 contains only binary digits; 102 does not.

public class BinaryDigitCheck {
    public static void main(String[] args) {
        int num = 110130111;
        int temp = num;
        boolean isBinary = true;
        while (temp != 0) {
            int lastDigit = temp%10;
            temp /= 10;
            // Only zero and one are valid binary digits.
            if (lastDigit != 0 && lastDigit != 1) {
                isBinary = false;
            }
        }
        if (isBinary) {
            System.out.println("yes");
        }
    }
}
