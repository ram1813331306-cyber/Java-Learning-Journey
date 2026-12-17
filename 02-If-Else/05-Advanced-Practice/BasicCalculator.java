// Question: Perform arithmetic using a selected operator
// Concept and example: A calculator selects an operation; example: 8 + 2 = 10.

import java.util.Scanner;
public class BasicCalculator {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter a: ");
        int a=sc.nextInt();

        System.out.print("Enter b: ");
        int b=sc.nextInt();

        System.out.print("Enter operator(+,-,*,/): ");
        char op=sc.next().charAt(0);

        if(op =='+'){
            System.out.println("Result: " + (a+b));
        }
        else if(op=='-'){
            System.out.println("Result: " + (a-b));
        }
        else if(op=='*'){
            System.out.println("Result: " + (a*b));
        }
        else if(op=='/'){
                if(b!=0){
            System.out.println("Result: " + (a/b));
        }
            else{
            System.out.println("Cannot divide by 0");

            }
        }
        else{
            System.out.println("Invalid");
        }
        sc.close();
    }
}
