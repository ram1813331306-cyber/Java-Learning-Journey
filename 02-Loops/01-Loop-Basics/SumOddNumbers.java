// Question: Sum odd numbers from 1 to 50
// Concept and example: Odd numbers leave remainder 1 when divided by 2; example: 7.

public class SumOddNumbers{
    public  static void main (String[]args){
        int sum=0;

        for(int i=1;i<=50;i++){

            if(i%2!=0){
                sum=sum+i;

            }

        }
        System.out.println(sum);

    }
}
