package practiceproblems;

import java.util.Arrays;

/**
 * https://leetcode.com/problems/candy/
 */
class Candy {


    public static void main(String[] args) {
        Candy candy = new Candy();

        int[] ratings = {2, 4, 2, 6, 1, 7, 8, 9, 2, 1};
        System.out.println(candy.candy(ratings));
    }

    int candy(int[] ratings) {
        int size = ratings.length;
        if (size <= 1) {
            return size;
        }

        // Let's dry-run the array [1, 2, 5, 4, 3, 2, 1]
        // Step 1: Initialize
        //Every child starts with 1 candy.
        //num = [1, 1, 1, 1, 1, 1, 1]
        int[] num = new int[size];
        Arrays.fill(num, 1);


        //Step 2: Left-to-Right Pass
        //State after Left-to-Right: [1, 2, 3, 1, 1, 1, 1]
        for (int i = 1; i < size; i++) {
            if (ratings[i] > ratings[i - 1]) {
                num[i] = num[i - 1] + 1;
            }
        }

        //In your example [..., 5, 4, 3, 2, 1]:Left-to-Right Pass:The 5 gets some number (let's say 3).
        // The 4 is smaller than 5 -> 1.
        // The 3 is smaller than 4 -> 1.
        // The 2 is smaller than 3 -> 1.
        // The 1 is smaller than 2 -> 1.
        // Result: [..., 3, 1, 1, 1, 1]
        // Wait! This is illegal.
        // The 5 has more than the 4
        // but the 4 has the same as the 3, and the 3 has the same as the 2.
        // The "downslide" is totally broken.

        //Step 3: Right-to-Left Pass
        //Now we look at the right neighbor. If current rating > right neighbor, we use num[i] = Math.max(num[i+1] + 1, num[i]).
        //array [1, 2, 5, 4, 3, 2, 1]
        //State after Left-to-Right: [1, 2, 3, 1, 1, 1, 1]
        //Index 5 (Rating 2 > 1): max(num[6]+1, num[5]) → max(2, 1) → 2
        //Index 4 (Rating 3 > 2): max(num[5]+1, num[4]) → max(3, 1) → 3
        //Index 3 (Rating 4 > 3): max(num[4]+1, num[3]) → max(4, 1) → 4
        //Index 2 (Rating 5 > 4): * Requirement from Right: Child needs num[3] + 1 = 5 candies.
        //Current value from Left: Child already has 3 candies.
        //num[2] = Math.max(5, 3) → 5
        //Index 1 (Rating 2 < 5): No change → 2
        //Index 0 (Rating 1 < 2): No change → 1
        //Final State: [1, 2, 5, 4, 3, 2, 1]


        for (int i = size - 1; i > 0; i--) {
            if (ratings[i - 1] > ratings[i]) {
                num[i - 1] = Math.max(num[i] + 1, num[i - 1]);
            }
        }
        int result = 0;
        for (int i = 0; i < size; i++) {
            result += num[i];
        }
        return result;
    }
}