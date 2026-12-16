// Question: Print a combination of letter-like star shapes
// Concept and example: Nested loops draw shapes using row and column conditions.

public class LetterPatternCombination {
    public static void main (String[]args){
        int n=11;

        for(int i=0;i<n;i++){

            for(int j=0;j<n;j++){

                if(j==0 || j==(n-1) || i==j ){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }

            System.out.print("  ");

            for(int j=0;j<n;j++){

                if(i==0 && j>0 && j<(n-1)/2 || j==0 && i>0 || i==(n-1)/2  &&  j<=(n-1)/2 || j==(n-1)/2 && i>0){
                        System.out.print(" *");
                }
                else {
                System.out.print("  ");
                }

            }
                System.out.print(" ");

            for(int j=0;j<n;j++){

                if( (i >= n/2) && (i == j || i + j == n - 1) ) {
                System.out.print("*");
                }
                else {
                System.out.print("  ");
                }

            }
            System.out.println();

        }

    }

}
