package patterns.backtracking;

//https://leetcode.com/problems/partition-to-k-equal-sum-subsets/
// same as ArrangeMatchStick
public class PartitionArrayToK {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int sum = 0;
        for (int n : nums) {
            sum += n;
        }

        if (sum % k != 0)
            return false;

        return dfs(nums, 0, new int[k], sum / k);
    }

    public boolean dfs(int[] nums, int index, int[] sums, int target) {
        // Base case: all numbers have been assigned to a bucket
        if (index == nums.length)
            return true;

        //for (int i = 0; i < k; i++): Walking to the back of the truck and checking every crate starting from the first one.
        //sums[i] += matchsticks[index]: Placing the package in the crate.
        //dfs(index + 1): Picking up the next package on the clipboard and walking back to the first crate.
        //sums[i] -= matchsticks[index]: Taking the package back out because you hit a dead end later on.
        for (int i = 0; i < sums.length; i++) {
            //You try putting the 9kg in Crate 0. You spend an hour trying to fit the rest of the surrounding packages,
            // but you realize it’s impossible to balance. You take the 9kg out.
            //Now, the loop moves to i = 1. You try putting that same 9kg in Crate 1.
            //Wait! Crate 1 is exactly the same as Crate 0 was. If the 9kg package didn't work in the first empty crate,
            //it's definitely not going to work in the second empty crate.
            if (i > 0 && sums[i] == sums[i - 1])
                continue;

            // Optimization: Don't overflow the bucket
            if (sums[i] + nums[index] <= target) {
                sums[i] += nums[index]; // Action
                if (dfs(nums, index + 1, sums, target))
                    return true; // Recurse
                sums[i] -= nums[index]; // Backtrack
            }

            // Another optimization: If the bucket is empty, and we couldn't
            // fit the number, no point trying other empty buckets.
            if (sums[i] == 0)
                break;
        }
        return false;
    }
}
