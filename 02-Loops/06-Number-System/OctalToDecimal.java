// Question: Convert the octal digits 55 to decimal.
//
// Concept and example:
// Octal uses base 8 (digits 0 to 7); decimal uses base 10.
// Multiply each octal digit by its positional power of 8 and add the results.
// Example: octal 55 = 5 * 8^1 + 5 * 8^0 = decimal 45.

public class OctalToDecimal {
    public static void main(String[] args) {
        int num = 55;
        int power = 0;
        int octalNumber = 0;
        int temp = num;
        while (temp != 0) {
            int lastdigit = temp%10;
            // Multiply each digit by its positional power of eight.
            octalNumber += Math.pow(8, power)*lastdigit;
            power++;
            temp /= 10;
        }
        System.out.println(octalNumber);
    }
}
