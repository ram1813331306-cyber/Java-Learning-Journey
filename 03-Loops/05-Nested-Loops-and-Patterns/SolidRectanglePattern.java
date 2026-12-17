// Question: Print a rectangle of stars
// Concept and example: Nested loops repeat columns for each row.

class SolidRectanglePattern{
    public static void main (String []args){
        int n=10;

        for(int i=0;i<=4;i++){

            for(int k=0;k<=n;k++){
                System.out.print("*");
            }
            System.out.println();
        }

    }
}
