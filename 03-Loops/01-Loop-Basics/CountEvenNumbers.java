// Question: Count even numbers from 1 to 100
// Concept and example: Even numbers are divisible by 2; example: 8.

public class CountEvenNumbers{
    public  static void main (String[]args){
        int count=0;

        for(int i=1;i<=100;i++){

            if(i%2==0){
                count++;

            }

        }
        System.out.println(count);

    }
}
