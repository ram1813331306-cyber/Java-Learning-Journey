// Question: Print a letter-like star pattern
// Concept and example: Row and column conditions select the visible stars.

public class LetterLikePattern {
    public static void main (String[]args){
        int n=9;

        for(int i=0;i<n;i++){

            for(int j=0;j<n;j++){

                if(i==0 && j>0 && j<(n-1)/2 || j==0 && i>0 || i==(n-1)/2  &&  j<=(n-1)/2 || j==(n-1)/2 && i>0){
                        System.out.print(" *");
                }
                else {
                System.out.print("  ");
                }

            }
            System.out.println();
        }
    }
}
