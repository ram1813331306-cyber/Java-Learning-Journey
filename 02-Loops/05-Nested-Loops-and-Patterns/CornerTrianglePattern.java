// Question: Print a grid with triangular corner regions
// Concept and example: Coordinate inequalities select triangular regions in a grid.

public class CornerTrianglePattern {
    public static void main (String[]args){
        int n=21;

        for(int i=0;i<n;i++){

            for(int j=0;j<n;j++){

                if(i==0 && j<=(n-1)/2 || j==0 && i<=(n-1)/2   ||  i+j<=(n-1)/2 ||
                 i==0 && j>=(n-1)/2   || j==n-1 && i<=(n-1)/2 ||  j-i>=(n-1)/2 ||
                 j==0 && i>=(n-1)/2   || i-j>=(n-1)/2 || j==0 &&  j>=(n-1)/2   ||
                 i+j>=(n-1)+(n-1)/2){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

}
