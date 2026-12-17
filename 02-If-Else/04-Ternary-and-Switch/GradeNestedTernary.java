// Question: Assign grades using nested ternary operators
// Concept and example: Nested ternaries express multiple choices; example: 80 gives B.

public class GradeNestedTernary {
public static void main (String[]args){

// Ek integer marks diya hai. Uske basis par grade assign karna hai:

// marks >= 90 → "A"
// marks >= 75 → "B"
// marks >= 50 → "C"
// marks < 50 → "Fail"

int marks = 10;
String res = ( marks>=90 ) ? "A" :
             ( marks>=75 ) ? "B" :
             ( marks>=50 ) ? "C" :
                        "Fail";
System.out.println(res);

    }
}
