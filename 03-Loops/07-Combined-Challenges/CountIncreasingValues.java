// Question: Count values at least five and greater than the previous value
// Concept and example: A running previous value enables adjacent comparisons.

import java.util.Scanner;

public class CountIncreasingValues{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        for(int i=0;i<t;i++){
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if(a+b==c || a*b==c ||(a/b==c||b/a==c ||a-b==c)){
            System.out.println("Yes");
        }

        else{
            System.out.println("No");

        }

        }

}
}
