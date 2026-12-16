// Question: Reverse the digits of a positive integer
// Concept and example: Repeated remainder and division extract digits; example: 123 becomes 321.

import java.util.*;
public class ReverseNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int reverse =0;

        while(n>0){
            // Extract the last decimal digit.
            int digit = n%10;
            reverse=reverse*10+digit;
            // Remove the last decimal digit.
            n=n/10;
        }
        System.out.println(reverse);
    }

}
