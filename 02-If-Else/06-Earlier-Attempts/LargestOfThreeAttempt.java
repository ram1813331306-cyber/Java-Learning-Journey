// Question: Attempt to find the largest of three numbers
// Concept and example: The maximum is the greatest value; example: max(3,8,5) is 8.
// Review note: Not all input orderings are handled.

import java.util.Scanner;
public class LargestOfThreeAttempt {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        int l = sc.nextInt();

        if(n<=m && m<=l){

            System.out.println(l);
        }
        else if(m<=l && l<=n) {
            System.out.println(n);
        }
        else {
            System.out.println(m);
        }

    }

}
