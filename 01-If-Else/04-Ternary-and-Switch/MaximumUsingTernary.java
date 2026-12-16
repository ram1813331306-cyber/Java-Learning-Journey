// Question: Find the largest of three values using ternary
// Concept and example: A ternary selects a value based on a condition; example: max(30,40,50)=50.

class MaximumUsingTernary{
    public static void main (String [] args){
//     int a = 34;
//     int b = 30;
// String res = (a>b)? "a is greater":"b is less";
// System.out.println(res);

int x=30;
int y=40;
int z=50;
int res = (x>y)? (x>z ? x:z):(y>z?  y:z);

System.out.println(res);

    }

}
