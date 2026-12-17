// Question: Check voting eligibility by age
// Concept and example: A threshold compares a value with a limit; example: age 18 qualifies.

import java.util.Scanner;
public class VotingEligibility {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int age = sc.nextInt();

        if(age>=18){

            System.out.println("I can vote.");
        }
        else{

            System.out.println("I can't vote.");
        }
        sc.close();
    }

}
