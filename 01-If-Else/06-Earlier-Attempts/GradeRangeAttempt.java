// Earlier unfinished digit-sum attempt; not a grade solution.

import java.util.*;
public class GradeRangeAttempt {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int iltration = 0;

        int s = 0;
        // Continue while the loop condition remains true.
        while(n>0){
            // Extract the last decimal digit.
            int digit = n%10;
            s+=digit;
            // Remove the last decimal digit.
            n=n/10;

        }
        System.out.println(s);

        if(s%3==0 && s%5==0){
            n=(n-s);

        }
        else if (s%3==0){
                if(n%2==0){
                n=(n/2);
            }
            else{
                n=(n-s);
            }
        }
        else if (s%5==0){
            n=(n+s);
        }
                if(n%2==0){
                n=(n/2);
            }
            else{
                n=(n-1);
            }
        }

    }
