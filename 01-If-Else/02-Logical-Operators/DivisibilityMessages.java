// Question: Print divisibility messages for 3 and 5
// Concept and example: A number is divisible when remainder is zero; example: 15 is divisible by both.

import java.util.Scanner;
public class DivisibilityMessages {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if(n%15==0){

            System.out.println("Divisible by 3 & 5");
        }
        if(n%5==0) {
            System.out.println("Divisible by 5");
        }

        if(n%3==0) {

            System.out.println("Divisible by 3");
        }

    }

}
