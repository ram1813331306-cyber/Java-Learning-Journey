// Question: Check whether an integer is a palindrome
// Concept and example: A palindrome reads the same backward; example: 121.

import java.util.*;
public class PalindromeCheck {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int original = n;

        int reverse = 0;

        while(n>0){
            // Extract the last decimal digit.
            int digit = n%10;
            reverse = reverse*10+digit;
            // Remove the last decimal digit.
            n = n/10;
        }

        if(original==reverse){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Non-Palindrome");
        }

    }
}
