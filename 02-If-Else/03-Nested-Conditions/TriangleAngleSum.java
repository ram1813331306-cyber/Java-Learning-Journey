// Question: Check whether three angles sum to 180
// Concept and example: Triangle interior angles sum to 180 degrees; example: 60,60,60.

import java.util.*;
public class TriangleAngleSum {
    public static void main(String[] args) {

        Scanner num = new Scanner (System.in);
        int a = num.nextInt();
        int b = num.nextInt();
        int c = num.nextInt();

        if(a>0 && b>0 && c>0 && (long)a+b+c==180){

            System.out.println("Valid Triangle" );

        }
        else{

            System.out.println("Invalid Triangle");
        }

        num.close();

    }

}
