// Question: Classify an integer by sign and parity
// Concept and example: Parity indicates even or odd; example: -3 is negative odd.

import java.util.Scanner;
public class SignAndParityIfElse {
    public static void main (String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Insert any number:---");
        int n = sc.nextInt();

        // Question:-----

// Ek integer num diya hai. Uske basis par output print karna hai:

// Agar number positive hai:
// even hai → "Positive Even"
// odd hai → "Positive Odd"
// Agar number negative hai:
// even hai → "Negative Even"
// odd hai → "Negative Odd"
// Agar number 0 hai:
// "Zero"

// Solution:-----

// Check the condition before executing this branch.
if (n==0){
    System.out.println("Zero");
}else if (n>0){
    // Check the condition before executing this branch.
    if (n%2==0){
        System.out.println("Positive Even");
    }else  {
        System.out.println("Positive Odd");
    }

    }
    else{
       // Check the condition before executing this branch.
       if(n%2==0){
        System.out.println("Negative Even");
       } else  {
        System.out.println("Negative Odd");
       }

    } sc.close();
}

    }
