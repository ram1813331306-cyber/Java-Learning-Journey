// Question: Classify a triangle using angles
// Concept and example: Equilateral angles are all 60; isosceles has two equal angles.

import java.util.*;
public class TriangleTypeByAngles {
    public static void main(String[]args){

        Scanner angle = new Scanner (System.in);
        int a = angle.nextInt();
        int b = angle.nextInt();
        int c = angle.nextInt();

        if(a<=0 || b<=0 || c<=0 || (long)a+b+c!=180) {
            System.out.println("Invalid Triangle");
        }
        else if(a==b && b==c && a==60 ){

            System.out.println("Equilateral Triangle" );

        }
        else if((a==b || a==c || b==c)&& a+b+c==180){

            System.out.println("Isosceles Triangle");
        }
        else{

            System.out.println("Scalene Triangle");
        }

        angle.close();

    }

}
