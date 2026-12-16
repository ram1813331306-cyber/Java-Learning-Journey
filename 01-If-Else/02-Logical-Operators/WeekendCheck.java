// Question: Use OR to check whether day 6 or 7 is a weekend.
// Example: 7 -> Weekend

import java.util.Scanner;

public class WeekendCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int day = sc.nextInt();
        if (day < 1 || day > 7) {
            System.out.println("Invalid day");
        } else if (day == 6 || day == 7) {
            System.out.println("Weekend");
        } else {
            System.out.println("Weekday");
        }
        sc.close();
    }
}
