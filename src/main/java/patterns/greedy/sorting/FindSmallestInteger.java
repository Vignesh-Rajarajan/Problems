package patterns.greedy.sorting;

import java.util.Arrays;

/**
 * https://www.geeksforgeeks.org/find-smallest-value-represented-sum-subset-given-array/
 * Given a sorted array (sorted in non-decreasing order) of positive numbers,
 * find the smallest positive integer value
 * that cannot be represented as sum of elements of any subset of given set.
 * Expected time complexity is O(n).
 *
 *
 */
class FindSmallestInteger {
    int findSmallest(int[] arr) {
        int res = 1;

        // Sort the array
        Arrays.sort(arr);

        // Traverse the array and increment 'res' if arr[i] is
        // smaller than or equal to 'res'.
        for (int i = 0; i < arr.length && arr[i] <= res; i++) {
            res += arr[i];
        }

        return res;
    }
}