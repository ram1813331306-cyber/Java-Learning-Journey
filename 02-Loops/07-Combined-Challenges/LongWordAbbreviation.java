// Question: Abbreviate words longer than ten characters
// Concept and example: Keep first and last letters and count the middle; example: localization becomes l10n.

import java.util.*;
public class LongWordAbbreviation {
    public static void main (String[]args){

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();     // Test cases

        for(int i=0;i<t;i++){

            String str = sc.next();
            int n = str.length();

            if(n>10){

                char first = str.charAt(0);
                char last = str.charAt(n-1);

                System.out.println(first + "" + (n-2) + "" + last);

            }
            else{
                System.out.println(str);
            }

        }
        sc.close();
    }

}
