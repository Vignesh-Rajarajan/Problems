package practiceproblems;

/**
 * https://leetcode.com/problems/can-place-flowers/
 */
public class CanPlaceFlower {

    public boolean canPlaceFlowers(int[] flowerbed, int n) {

        int flowerCounts = 0;
        for (int i = 0; i < flowerbed.length && flowerCounts < n; i++) {
            if (flowerbed[i] == 0) {
                int prev = i > 0 ? flowerbed[i - 1] : 0;
                int next = i < flowerbed.length - 1 ? flowerbed[i + 1] : 0;

                if (prev == 0 && next == 0) {
                    flowerbed[i] = 1;
                    flowerCounts++;
                }
            }
        }


        return flowerCounts == n;
    }

    //1. The Core Idea: The "Gap" Rule
    //When you find a sequence of zeros (a gap) between two ones, you are looking for how many flowers can fit.
    //If you have 3 zeros (1, 0, 0, 0, 1), you can only fit 1 flower in the middle.
    //If you have 5 zeros (1, 0, 0, 0, 0, 0, 1), you can fit 2 flowers (1, 0, **X**, 0, **X**, 0, 1).
    //The formula (count - 1) / 2 is just a mathematical way of saying:
    // "Take the gap, subtract the mandatory buffers needed next to the existing flowers, and see what's left."

    //Scenario A: The Middle [1, 0, 0, 0, 1]
    //The formula (3 - 1) / 2 gives you 1.
    //You can only plant 1 flower: [1, 0, X, 0, 1].
    //Why? You need a space after the first 1 and a space before the last 1.
    //Scenario B: The End [1, 0, 0, 0]
    //The final check count / 2 (which is 3 / 2) gives you 1.
    //Wait, let's look at [1, 0, 0, 0, 0]. Here, count is 4.
    //The final check 4 / 2 gives you 2.
    //You can plant 2 flowers: [1, 0, X, 0, X].
    //Why? Because there is no 1 at the end to block you, you can put a flower right in the very last slot.
    public boolean canPlaceFlowersNonMutating(int[] flowerbed, int n) {
        int count = 1;
        int result = 0;
        for (int j : flowerbed) {
            if (j == 0) {
                count++;
            } else {
                result += (count - 1) / 2;
                count = 0;
            }
        }
        //In the loop, your code only calculates result when it hits a 1 (a flower).
        //If the flowerbed ends with a bunch of zeros,
        //the loop finishes without ever hitting that else block to do the math for that last gap.
        if (count != 0) result += count / 2;
        return result >= n;
    }
}
