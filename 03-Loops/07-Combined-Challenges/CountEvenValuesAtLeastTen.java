// Question: Count input values that are even and at least ten
// Concept and example: A counter tracks values satisfying both conditions; example: 12 qualifies.

import java.util.*;
public class CountEvenValuesAtLeastTen {
        public static void main (String[] args){

	Scanner sc = new Scanner (System.in);
            int n = sc.nextInt();
            int previousProb=0;
            int count=0;

        for(int i=1;i<n;i++){

            int impovementDay = sc.nextInt();

        if(impovementDay - previousProb >= 3 ){

            count++;
        }

        previousProb=impovementDay;
    }

        System.out.println(count);

        }
    }
