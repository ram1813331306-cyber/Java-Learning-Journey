// Question: Print even values in a sequence increasing by three
// Concept and example: A step controls the loop increment; example: 2,5,8 yields 2 and 8.

public class EvenNumbersWithStep {
    public static void main (String[]args){

        for(int i=2;i<=100;i+=3){

            if(i%2==0){

                System.out.println(i);
            }

        }

    }
}
