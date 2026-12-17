// Question: Print odd numbers below 10 using break and continue.

import java.util.Scanner;

public class BreakContinue {
    public static void main(String[] args) {
        for (int i = 1; i <= 20; i++) {
            if (i == 10) break;
            if (i % 2 == 0) continue;
            System.out.println(i);
        }
    }
}
