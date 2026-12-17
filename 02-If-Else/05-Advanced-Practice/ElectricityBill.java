// Question: Calculate a practice bill using progressive slabs: first 100 at 5, next 100 at 7, rest at 10.
// Example: 250 -> 1700

import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int units = sc.nextInt();
        if (units < 0) {
            System.out.println("Invalid units");
        } else if (units <= 100) {
            System.out.println(units * 5L);
        } else if (units <= 200) {
            System.out.println(500 + (units - 100) * 7L);
        } else {
            System.out.println(1200 + (units - 200) * 10L);
        }
        sc.close();
    }
}
