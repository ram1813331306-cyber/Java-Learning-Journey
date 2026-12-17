// Question: Print palindromes from 1 to 1000
// Concept and example: A palindrome reads the same backward; example: 121.

// print all palidrome from 1 to 1000
public class PalindromeNumbers {
    public static void main(String[] args) {

        for(int i=1;i<=1000;i++){
            int reverse = 0;

            for (int j=i;j!=0;j/=10){
                // Extract the last decimal digit.
                int lastDigit = j%10;
                reverse = (reverse*10) + lastDigit;

            }

            if(i==reverse){
                System.out.print(i+ " ");
            }
        }

    }

}
