// Question: Identify the quadrant or axis of a point
// Concept and example: Quadrants depend on signs of x and y; example: (2,3) is quadrant I.

import java.util.Scanner;
public class CoordinateQuadrant {
    public static void main(String[] args) {

        Scanner point = new Scanner (System.in);
        int x = point.nextInt();
        int y = point.nextInt();

        if(x>0 && y>0){
            System.out.println("lies in 1st Quadrant");
        }
        else if(x<0 && y>0){
            System.out.println("lies in 2nd Quadrant");
        }
        else if(x<0 && y<0){
            System.out.println("lies in 3rd Quadrant");
        }
        else if(x>0 && y<0){
            System.out.println("lies in 4th Quadrant");
        }
        else if(x==0 && y==0){
            System.out.println("At the origin");
        }
        else if(y==0){
            System.out.println("On X-Axis");
        }
        else if(x==0 ){
            System.out.println("On Y-Axis");
        }

        point.close();

        }

    }

// Check whether a point (x, y) lies in:
// 1st, 2nd, 3rd, or 4th quadrant
