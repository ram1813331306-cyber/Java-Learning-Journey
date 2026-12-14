// Question: Perform basic bitwise operations.
// Concept: Bitwise operators work on binary digits. For example, 5 & 3 gives 1.

public class BitwiseOperators {
    public static void main(String[] args) {
        int a = 5;
        int b = 3;
        System.out.println(a & b);
        System.out.println(a | b);
        System.out.println(a ^ b);
        System.out.println(~a);
        System.out.println(a << 1);
        System.out.println(a >> 1);
    }
}

// Sample output:
// 1
// 7
// 6
// -6
// 10
// 2
