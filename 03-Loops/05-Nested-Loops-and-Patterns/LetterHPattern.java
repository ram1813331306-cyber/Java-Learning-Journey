// Question: Print an H-shaped star pattern
// Concept and example: The H uses two vertical edges and a middle horizontal row.

public class LetterHPattern {
    public static void main (String []args){
        int n=5;

        for(int i=0;i<n;i++){

            for(int j=0;j<n;j++){

                if(i==(n-1)/2 || j==4 || j==0){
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
