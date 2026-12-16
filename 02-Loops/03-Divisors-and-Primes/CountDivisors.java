// Question: Count positive divisors of a number
// Concept and example: A divisor divides exactly; example: 6 has 1,2,3,6.

import java.util.*;
public class CountDivisors {
    public  static void main (String[]args){

            Scanner sc = new Scanner (System.in);
            int n = sc.nextInt();
            int count=0;

        for(int i=1;i<=n;i++){

            if(n%i==0){
                count++;

            }

            }
            System.out.println(count);

        }
    }
