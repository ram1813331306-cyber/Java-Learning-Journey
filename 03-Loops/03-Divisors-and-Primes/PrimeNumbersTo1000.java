// Question: Print primes from 1 to 1000
// Concept and example: A prime has exactly two positive divisors; example: 7.

// Find all prime numbers between 1 to 1000

import java.util.Scanner;

public class PrimeNumbersTo1000 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        for(int i=1;i<=1000;i++){
            boolean isPrime = true;

            for(int j=2;j<=Math.sqrt(i);j++){

            if(i%j==0){
                isPrime = false;
                break;

            }
        }

            if(i==1){
                isPrime = false;

            }

            if(isPrime){
                System.out.println(i+ " ");
            }

        }
    }

}
