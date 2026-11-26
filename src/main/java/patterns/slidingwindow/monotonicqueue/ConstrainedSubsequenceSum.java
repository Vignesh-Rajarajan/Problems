package patterns.slidingwindow.monotonicqueue;

import java.util.ArrayDeque;
import java.util.PriorityQueue;

public class ConstrainedSubsequenceSum {
    public int constrainedSubsetSum(int[] nums, int k) {
        int max = nums[0];
        ArrayDeque<int[]> deque = new ArrayDeque<>();
        for (int i = 0; i < nums.length; i++) {
            while (!deque.isEmpty() && deque.peekFirst()[1] < i - k) {
                deque.removeFirst();
            }
            int cur = 0;
            if (!deque.isEmpty()) {
                cur = deque.peekFirst()[0];
            }
            cur += nums[i];
            max = Math.max(max, cur);
            if (cur > 0) {
                while (!deque.isEmpty() && deque.peekLast()[0] <= cur) {
                    deque.removeLast();
                }
                deque.addLast(new int[]{cur, i});
            }
        }
        return max;
    }

    //Think of this code as a game where you’re trying to find the highest possible score by jumping through an array of numbers
    public int constrainedSubsetSumHeap(int[] nums, int k) {
        int res = nums[0];
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(
                (a, b) -> b[0] - a[0] // max_sum, index
        );
        //The PriorityQueue acts like a "leaderboard." It stores two things for every jump you've made:
        //The total score you had when you landed there.
        //The index (position) of that landing.
        maxHeap.offer(new int[]{nums[0], 0});

        for (int i = 1; i < nums.length; i++) {
            //Before you make a new jump, you check the leader at the top of the heap.
            // If that leader’s position is more than $k$ steps behind you, you can't reach them.
            // You toss them out (poll) and look at the next best one until you find a score you can actually reach.
            while (i - maxHeap.peek()[1] > k) {
                maxHeap.poll();
            }

            //When you stand at position i, you have two choices to get the best score:
            //Start fresh: Just take the value at nums[i] (useful if all previous scores were deeply negative).
            //Keep the momentum: Take the best available score from the heap (maxHeap.peek()[0]) and add the current number to it.
            int curMax = Math.max(nums[i], nums[i] + maxHeap.peek()[0]);
            res = Math.max(res, curMax);

            //The core of the algorithm is Dynamic Programming.
            //Each time we "add back" a value to the heap, we are saving the best possible score that ends at that specific index.
            //The Heap acts as a sliding window of previous "best endings."
            maxHeap.offer(new int[]{curMax, i});
        }

        //nums = [10, -2, -10, 5, 20], k = 2
        // +-------+------+--------+----------------+--------------------------+---------+
        //| Index | Num  | Action | Valid Heap Top | Calculation (curMax)     | Result  |
        //+-------+------+--------+----------------+--------------------------+---------+
        //|   0   |  10  | Offer  |      N/A       | Initial: 10              | res=10  |
        //|   1   |  -2  | Offer  |    [10, 0]     | max(-2, -2 + 10) = 8     | res=10  |
        //|   2   | -10  | Offer  |    [10, 0]     | max(-10, -10 + 10) = 0   | res=10  |
        //|   3   |   5  | Poll* |    [8, 1]       | max(5, 5 + 8) = 13       | res=13  |
        //|   4   |  20  | Offer  |    [13, 3]     | max(20, 20 + 13) = 33    | res=33  |
        //+-------+------+--------+----------------+--------------------------+---------+
        //*At Index 3, [10, 0] was polled because (3 - 0) > k.

        return res;
    }
}
