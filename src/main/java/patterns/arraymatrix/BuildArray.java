package patterns.arraymatrix;

import java.util.Arrays;

/**
 * https://leetcode.com/problems/build-array-from-permutation/
 * <p>
 * tricky
 */
public class BuildArray {

    public static int[] buildArray(int[] nums) {
        /**
         *
         * The Intuition: "Bit-Packing" for Integers
         * Think of each element in the array as a container.
         * Normally, an integer variable holds one value.
         * However, if we know the maximum possible value of the numbers,
         * we can "pack" two different numbers into a single memory slot and then "unpack" them later.
         * This is conceptually similar to how a long (64-bit) can hold
         * two int (32-bit) values side-by-side, or how the number 52 stores both a 5 and a 2 in the tens and ones places.

         a = r +bq Euclid's Division algorithm
         The solution uses the Euclidean Division Lemma:
         a = qb + r
         r (Remainder): The original value (nums[i]).
         b (Quotient): The new value we want to store (nums[nums[i]]).
         q (Divisor): A constant larger than any possible value in the array. 
         In your code, this is 1000.
         By transforming every element into this qb + r format, 
         we can retrieve both the old and new values whenever we want:
         Old Value: nums[i] % q
         New Value: nums[i] / q
         */

        int n = nums.length;
        // Build the final value on the first iteration
        for (int i = 0; i < n; ++i) {
            int r = nums[i];
            // We need nums[nums[i]], but nums[nums[i]] might have already been modified.
            // So we use % 1000 to extract ONLY the original 'r' part.
            int b = nums[nums[i]] % 1000;

            nums[i] = 1000 * b + r;
        }
        //Now the array is full of large numbers (e.g., if r=2 and b=5, the value is 5002).
        // We don't need the r anymore,so we perform integer division to keep only the b.
        for (int i = 0; i < n; ++i) {
            nums[i] /= 1000;
        }
        return nums;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(buildArray(new int[]{5, 0, 1, 2, 3, 4})));
    }
}
