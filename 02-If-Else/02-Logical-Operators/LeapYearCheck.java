// Question: Check whether a year is a leap year
// Concept and example: Gregorian leap years are divisible by 4 except centuries not divisible by 400; example: 2000.

import java.util.Scanner;
public class LeapYearCheck {
    public static void main (String []args ){
        Scanner sc=new Scanner(System. in);
        System.out.print("Enter year: ");
        int n = sc.nextInt();

        if(n > 0 && (n%400==0 || (n%4==0 && n%100!=0))){
            System.out.println("It is leap year");
        }
        else{
            System.out.println("It is not a leap year");
        }
sc.close();

    }

}
