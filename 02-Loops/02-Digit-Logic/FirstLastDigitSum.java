// Question: Add the first and last digits
// Concept and example: Remainder 10 gets the last digit; repeated division gets the first; example: 123 gives 4.

import java.util.Scanner;
public class FirstLastDigitSum {
    public static void main(String[]args){

        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();

        // Extract the last decimal digit.
        int lastDigit=n%10;

        while(n>=10){
            // Remove the last decimal digit.
            n = n/10;

        }
        int firstDigit=n;
            System.out.println(firstDigit+lastDigit);

    }

}
