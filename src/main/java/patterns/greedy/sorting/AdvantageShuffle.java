package patterns.greedy.sorting;

// https://leetcode.com/problems/advantage-shuffle/

import java.util.Arrays;
import java.util.PriorityQueue;

// Return any permutation of A that maximizes its advantage with respect to B.
//Input: A = [12,24,8,32], B = [13,25,32,11]
//Output: [24,32,8,12]
// Input: A = [2,7,11,15], B = [1,10,4,11]
// Output: [2,11,7,15]

// questions to ask :
//  "What is the maximum size of the input arrays?" (If $N > 10^4$, you know you must aim for $O(n \log n)$ or better).
// "Are there duplicate values in nums1 or nums2?" (This confirms if your sorting/matching logic needs to handle ties specifically).
// "Can the numbers be negative, or are they all non-negative?" (This helps you decide if you can use certain optimizations like Bucket Sort if the range is small)

// "Am I allowed to modify the input arrays in place, or should I treat them as read-only?"
//
public class AdvantageShuffle {
    public static int[] advantageCount(int[] A, int[] B) {
        //When you sort array A, you lose the original positions of those numbers—but that’s okay,
        // because the problem allows you to return any permutation of A
        Arrays.sort(A);

        //However, the order of B matters immensely.
        // You have to provide an answer where res[i] is compared against the original B[i].
        var pq = new PriorityQueue<Integer[]>((a, b) -> Integer.compare(b[0], a[0]));
        for (int i = 0; i < B.length; i++) {
            pq.offer(new Integer[]{B[i], i}); // add elements of B along with its index to max queue
        }
        int[] result = new int[A.length]; // new placeholder for result
        int lo = 0;
        int hi = A.length - 1; // start and end index
        //B is transformed to [32,25,13,11]
        //A is transformed to  [8,12,24,32]
        while (!pq.isEmpty()) {
            Integer[] opponent = pq.poll();
            int opponentValue = opponent[0];
            int originalIndex = opponent[1];
            /**
             * Two Rules:
             *      1) we should satisfy the biggest element first, because that's the hardest to satisfy
             *      2) If bigger element is not satisfiable we should put min element there and move on
             */
            if (A[hi] > opponentValue) {
                // Use our strong horse to secure a win at this original position
                result[originalIndex] = A[hi--];
            } else {
                // Our strongest can't beat them, so no one can.
                // Sacrifice our weakest horse here to save our stronger ones for later.
                result[originalIndex] = A[lo++];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        advantageCount(new int[]{12, 24, 8, 32}, new int[]{13, 25, 32, 11});
    }
}