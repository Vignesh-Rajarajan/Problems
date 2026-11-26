package practiceproblems;

/**
 * https://leetcode.com/problems/complex-number-multiplication
 */
public class ComplexNumberMultiply {

    static void main(String[] args) {
        ComplexNumberMultiply complexNumberMultiply = new ComplexNumberMultiply();
        System.out.println(complexNumberMultiply.complexNumberMultiply("1+1i", "1+1i"));
    }

    public String complexNumberMultiply(String num1, String num2) {
        // 1. Parse coefficients using a helper to keep logic clean
        int[] c1 = parseComplex(num1);
        int[] c2 = parseComplex(num2);

        int a = c1[0], b = c1[1];
        int c = c2[0], d = c2[1];

        // 2. Apply the FOIL method: (ac - bd) + (ad + bc)i
        //If you multiply (2 + 3i)(4 + 5i)
        // First: 2  times 4  =  8
        // Outer: 2  times 5i = 10i
        // Inner: 3i times 4  = 12i
        // Last: 3i  times 5i = 15i^2 = -15
        //(8 - 15) + (10i + 12i) = {-7 + 22i}
        int realPart = (a * c) - (b * d);
        int imaginaryPart = (a * d) + (b * c);

        return realPart + "+" + imaginaryPart + "i";
    }

    private int[] parseComplex(String s) {
        // Split by '+' and remove the 'i' from the second part
        String[] parts = s.split("\\+|i");
        return new int[]{
                Integer.parseInt(parts[0]),
                Integer.parseInt(parts[1])
        };
    }
}
