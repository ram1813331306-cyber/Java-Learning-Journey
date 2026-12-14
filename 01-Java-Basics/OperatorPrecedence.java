// Question: Compare expressions with and without parentheses.
// Concept: Multiplication is evaluated before addition unless parentheses change the order.

public class OperatorPrecedence {
    public static void main(String[] args) {
        int a = 10;
        int b = 5;
        int c = 2;
        System.out.println(a + b * c);
        System.out.println((a + b) * c);
    }
}

// Sample output:
// 20
// 30
