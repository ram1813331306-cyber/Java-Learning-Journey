// Question: Classify a character as vowel or consonant
// Concept and example: English vowels are a,e,i,o,u; example: E is a vowel.

import java.util.Scanner;
public class VowelOrConsonant {
    public static void main (String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Insert a character: ");
        char ch= sc.next().charAt(0);

        // convert to lowercase
        ch = Character.toLowerCase(ch);
        if(ch<'a' || ch>'z'){
            System.out.println("Invalid character");
        }
        else if(ch=='a'||ch=='e'||ch=='i'|| ch=='o'|| ch=='u'){
            System.out.println("Vowel");
        }
        else{
            System.out.println("Consonant");
        }
        sc.close();
    }

}
