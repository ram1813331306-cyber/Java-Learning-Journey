// Question: Find the largest of three integers, including ties.
// Example: 9 2 5 -> 9

import java.util.Scanner;

public class LargestOfThreePractice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        if (a >= b && a >= c) {
            System.out.println(a);
        } else if (b >= a && b >= c) {
            System.out.println(b);
        } else {
            System.out.println(c);
        }
        sc.close();
    }
}
