package patterns.backtracking;

import java.util.Arrays;

//https://leetcode.com/problems/matchsticks-to-square/
public class ArrangeMatchstick {
    public boolean makesquare(int[] matchsticks) {
        if (matchsticks == null || matchsticks.length < 4)
            return false;
        int sum = 0;
        for (int m : matchsticks)
            sum += m;
        if (sum % 4 != 0)
            return false;

        // 1. Sort descending
        Arrays.sort(matchsticks);
        reverse(matchsticks); // Helper to flip the sorted array

        return dfs(matchsticks, new int[4], 0, sum / 4);
    }

    public boolean dfs(int[] matchsticks, int[] sums, int index, int target) {
        if (index == matchsticks.length) {
            if (sums[0] == target && sums[1] == target && sums[2] == target && sums[3] == target) {
                return true;
            }
            return false;
        }

        //For every matchstick (at the current index),
        //the loop tries to "ask" each of the four sides of the square: "Can you hold this matchstick?"

        for (int i = 0; i < 4; i++) {
            // 2. Optimization: skip identical bucket sums
            //Imagine you have two empty sides: Side A = 0 and Side B = 0.
            //If you try putting a matchstick in Side A and it fails to lead to a solution,
            //there is zero reason to try putting that same matchstick in Side B.
            if (i > 0 && sums[i] == sums[i - 1])
                continue;

            if (sums[i] + matchsticks[index] > target) {
                continue;
            }
            sums[i] += matchsticks[index];
            if (dfs(matchsticks, sums, index + 1, target))
                return true;
            sums[i] -= matchsticks[index];

        }

        return false;
    }

    private void reverse(int[] matchsticks) {
        for (int i = 0, j = matchsticks.length - 1; i < j; i++, j--) {
            int temp = matchsticks[i];
            matchsticks[i] = matchsticks[j];
            matchsticks[j] = temp;
        }
    }
}
