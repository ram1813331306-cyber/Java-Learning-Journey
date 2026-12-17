// Question: Check primality by counting divisors
// Concept and example: A prime has exactly two positive divisors; example: 7.

import java.util.*;
public class PrimeCheckByDivisorCount {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;

        for(int i=1;i<=n;i++){

            if(n%i==0){
                count++;
            }
        }

            if(count==2){
                System.out.println("Prime");
            }
            else{
                System.out.println("Not Prime");
            }

    }

}
