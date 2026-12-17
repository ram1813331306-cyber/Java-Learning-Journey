// Question: Classify a number by sign
// Concept and example: Positive numbers exceed zero; negative numbers are below zero.

import java.util.Scanner;
class PositiveNegativeZero {
    public static void main (String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Insert any number: ");
        int n = sc.nextInt();
        if(n>0){
            System.out.println("Number is Positive");
        }
        else if(n<0){
            System.out.println("Number is Negative");
        }
        else{
            System.out.println("Neither Negative nor Positive");
        }

        sc.close();
    }

}
