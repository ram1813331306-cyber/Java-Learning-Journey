// Question: Use AND, OR and NOT operators.
// Concept: AND requires both conditions to be true, OR requires at least one, and NOT reverses a boolean value.

public class LogicalOperators {
    public static void main(String[] args) {
        int a = 20;
        int b = 3;

        System.out.println(a > 0 && b > 0);
        System.out.println(a > 0 || b > 0);
        System.out.println(!(a == b));
    }
}

// Sample output:
// true
// true
// true
