// Question: Print prime numbers from 1 to 100
// Concept and example: A prime has exactly two positive divisors; example: 7.

public class PrimeNumbersTo100 {
    public static void main(String[] args) {

        for(int i=1;i<=100;i++){
            int count=0;

            for(int j=1;j<=i;j++){

                if(i%j==0){
                    count++;
                }
            }

            if(count==2){
                System.out.println(i);
                }
            }
    }
}
