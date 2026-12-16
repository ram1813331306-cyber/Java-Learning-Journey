// Question: Find the middle of three distinct values
// Concept and example: The second largest of 2,9,5 is 5.
// Review note: Equal values are not handled explicitly.

import java.util.Scanner;
public class SecondLargestAlternative {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);

        System.out.print("a: ");
        long a=sc.nextLong();

        System.out.print("b: ");
        long b=sc.nextLong();

        System.out.print("c: ");
        long c=sc.nextLong();

        if((a>b && a<c)  || (a>c && a<b)){
            System.out.println("a is second largest number");
        }
        else if((b>c && b<a) || (b>a && b<c)){
            System.out.println("b is second largest number");
        }
        else{
            System.out.println("c is second largest number");
        }

        sc.close();
    }

}
