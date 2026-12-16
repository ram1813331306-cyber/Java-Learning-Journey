// Question: Check whether a number is perfect
// Concept and example: A perfect number equals the sum of its proper positive divisors; example: 6=1+2+3.

import java.util.*;
public class PerfectNumberCheck {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;

        for(int i=1;i<=n-1;i++){

            if(n%i==0){
                sum=sum+i;
            }

        }

        if(sum==n){
                System.out.println("Perfect");
        }
        else{
                System.out.println("Not Perfect");

        }

    }

}
