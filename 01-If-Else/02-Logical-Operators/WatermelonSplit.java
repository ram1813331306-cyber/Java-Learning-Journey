// Question: Check whether a weight can split into two positive even parts
// Concept and example: Even numbers are divisible by 2; example: 8 can split into 2 and 6.

import java.util.Scanner;
public class WatermelonSplit {
    public static void main(String[] args) {
    	    // Read input from the console.
    	    Scanner sc = new Scanner(System.in);
	       int w = sc.nextInt();
              if(w%2==0 && w>2){
            System.out.println("YES");
           }
           else{
            System.out.println("NO");
           }

    }
}
