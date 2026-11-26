package practiceproblems;

/**
 * Think of this problem like building towers out of Lego bricks,
 * but you have a "magic wand" that can double the height of every tower you've started building at the same time.
 * <p>
 * The Two Rules of the "Game"
 * Add a brick: You pick one specific tower and add 1 brick. (Cost: 1)
 * <p>
 * The Magic Wand: You double the height of every tower currently on the table. (Cost: 1)
 * <p>
 * If you want to build towers of heights {2, 3}, you want to use that magic wand as much as possible because it gives you "free" bricks for every tower simultaneously.
 *
 * Let's trace {2, 3} intuitively:
 * Look at the heights: {2, 3}.Is anyone odd? Yes, the 3.
 * We have to "un-add" that brick.Action: Subtract 1 from 3.Result: {2, 2} (Cost: 1)
 * Is anyone odd? No, they are both even! This is where we save money.
 * We "un-double" the whole set.Action: Divide everything by 2.Result: {1, 1} (Cost: 1)
 * Is anyone odd? Yes, both are. We have to "un-add" bricks from both, one by one.Action: Subtract 1 from the first 1, then subtract 1 from the second 1.
 * Result: {0, 0} (Cost: 2)Total Cost: $1 + 1 + 2 = 4$.
 */

// unsolved
class CountMinimumStepsToFormDesiredInputArray {
    public static int countMinOperations(int[] target) {
        int totalIncrements = 0;
        int maxDoubles = 0;

        for (int num : target) {
            int currentDoubles = 0;

            while (num > 0) {
                // If the number is odd, it requires an increment operation.
                // (Using bitwise AND to check if the last bit is 1)
                if ((num & 1) == 1) {
                    totalIncrements++;
                    num--;
                }

                // If still greater than 0, we can perform a doubling operation.
                if (num > 0) {
                    num >>= 1; // Bitwise shift right is equivalent to num / 2
                    currentDoubles++;
                }
            }
            // The global doubling count is limited by the largest number's "depth"
            maxDoubles = Math.max(maxDoubles, currentDoubles);
        }

        return totalIncrements + maxDoubles;
    }

    public static void main(String[] args) {

        int[] arr = {16, 16, 16};
        int n = arr.length;
        System.out.println(countMinOperations(arr)); // Output: 3

    }
} 
