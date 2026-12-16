// Question: Assign a grade from marks
// Concept and example: A grade threshold maps marks to a category; example: 95 gives A.

import java.util.Scanner;
public class GradeClassification {
    public static void main (String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your marks here: ");
        int marks=sc.nextInt();

        if(marks<0 || marks>100){
            System.out.println("Invalid marks");
        }
        else if(marks>=90){
            System.out.println(" Grade: A");
        }
        else if(marks>=70 && marks<90) {
            System.out.println("Grade : B");
        }
        else if(marks>=50 && marks<70){
            System.out.println("Grade : C");
        }
        else{
            System.out.println("Fail");
        }
        sc.close();
        }

    }
