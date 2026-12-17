// Question: Classify sign and parity using ternary operators
// Concept and example: A ternary chooses one of two values; example: -4 is negative even.

import java.util.Scanner;
public class SignAndParityTernary{
public static void main (String[]args){
   // Read input from the console.
   Scanner sc = new Scanner(System.in);
   System.out.print("Put any num:");
   int num = sc.nextInt();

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

  // int num= 59;
String res = (num ==0 ) ?  "Zero" :
            (num>0)     ? (num % 2== 0? "Positive Even" : "Positive odd"):
                          (num % 2== 0 ? "Negative Even": "Negative odd");
                        System.out.println(res);
                        sc.close();

}
     }
