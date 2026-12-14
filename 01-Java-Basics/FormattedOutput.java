// Question: Print values using print, println and printf.
// Concept: printf formats values; %.2f displays a decimal with two digits after the point.

public class FormattedOutput {
    public static void main(String[] args) {
        System.out.print("Hello ");
        System.out.println("Java");
        double marks = 85.567;
        System.out.printf("Marks: %.2f%n", marks);
    }
}

// Sample output:
// Hello Java
// Marks: 85.57
