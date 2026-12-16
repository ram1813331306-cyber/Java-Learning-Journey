// Question: Multiply the digits of an integer
// Concept and example: Digit extraction uses remainder 10; example: 234 gives 24.

import java.util.Scanner;

public class ProductOfDigits {
    public static void main(String[] args) {

        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();

        int multiply = 1;

        while(n>0){
            multiply *= n % 10;

                // Remove the last decimal digit.
                n/=10;

        }

            System.out.println(multiply);

    }

}
