// Question: Find the second largest distinct integer.
// Example: 9 9 5 -> 5

import java.util.Scanner;

public class SecondLargestOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        if (a == b && b == c) {
            System.out.println("No second largest");
        } else if (a == b) {
            System.out.println(Math.min(a, c));
        } else if (a == c || b == c) {
            System.out.println(Math.min(a, b));
        } else if ((a > b && a < c) || (a > c && a < b)) {
            System.out.println(a);
        } else if ((b > a && b < c) || (b > c && b < a)) {
            System.out.println(b);
        } else {
            System.out.println(c);
        }
        sc.close();
    }
}
