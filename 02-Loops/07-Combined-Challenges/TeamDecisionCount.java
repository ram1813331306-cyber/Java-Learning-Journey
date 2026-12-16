// Question: Count triples whose sum is at least two
// Concept and example: A counter tracks matching cases; example: 1,1,0 qualifies.

import java.util.Scanner;
public class TeamDecisionCount {
    public static void main(String[] args) {

    	    Scanner sc = new Scanner(System.in);
	       int t = sc.nextInt();
           int c=0;

	    while(t-->0){
	        int x = sc.nextInt();
	        int y = sc.nextInt();
            int z = sc.nextInt();

            if(x+y+z>=2){
             c++;
            }
}
System.out.println(c);
    }

}
