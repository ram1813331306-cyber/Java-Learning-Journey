// Question: Check whether a number is even and greater than ten
// Concept and example: Logical AND requires both conditions; example: 12 qualifies.

import java.util.Scanner;
public class EvenAndGreaterThanTen {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Insert number: ");
        long n=sc.nextLong();

        if(n>10 && n%2==0){
            System.out.println("Number is greater than 10 and even");
        }
        else{
            System.out.println("Condition not satisfied");
        }
        sc.close();
    }

}
