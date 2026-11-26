package patterns.backtracking.subsets;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//https://leetcode.com/problems/the-number-of-beautiful-subsets/
public class BeautifulSubsets {
    int count = 0;

    public int beautifulSubsets(int[] nums, int k) {
        Arrays.sort(nums);
        backtrack(nums, k, 0, new ArrayList<>());
        return count;
    }

    //Imagine nums = [2, 4, 6] and k = 2.
    //Call 1: current=[]. Not empty? No.
    //Loop i=0: Add 2. Call 2 (current=[2]).
    //current is not empty. Count = 1.
    //Loop i=1: 4 is not safe (4-2=2). Skip.
    //Loop i=2: 6 is safe. Add 6. Call 3 (current=[2, 6]).
    //current is not empty. Count = 2.
    //Loop ends (no more elements).
    //Backtrack to Call 1.
    //Loop i=1: Add 4. Call 4 (current=[4]).
    //current is not empty. Count = 3.
    //...and so on.
    private void backtrack(int[] nums, int k, int start, List<Integer> current) {
        // Each time we reach this point, 'current' is a valid beautiful subset
        if (!current.isEmpty()) {
            count++;
        }

        for (int i = start; i < nums.length; i++) {
            if (isSafe(current, nums[i], k)) {
                // 1. Action: Add the element
                current.add(nums[i]);

                // 2. Recurse: Move to the next possible elements
                backtrack(nums, k, i + 1, current);

                // 3. Backtrack: Remove the element to try the next 'i'
                current.remove(current.size() - 1);
            }
        }
    }

    private boolean isSafe(List<Integer> current, int num, int k) {
        for (int x : current) {
            if (Math.abs(x - num) == k) return false;
        }
        return true;
    }
}
