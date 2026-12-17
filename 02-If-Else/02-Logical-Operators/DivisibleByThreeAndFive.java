// Question: Check divisibility by both 3 and 5
// Concept and example: Both conditions must hold; example: 30 qualifies.

import java.util.Scanner;
public class DivisibleByThreeAndFive {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Insert number: ");
        int n=sc.nextInt();

        if(n%3==0 && n%5==0){
            System.out.println("Yes,Number is Divisible by 3 & 5");
        }
        else{
            System.out.println("Number does'nt Divisible");
        }
        sc.close();
    }

}
