package patterns.dp.fibonacci;

/**
 * https://leetcode.com/problems/count-binary-substrings
 * tricky
 */
public class CountBinaryStrings {

    //The "Group" Visualization
    //Instead of a string of 1s and 0s, think of the string as a sequence of group lengths.
    //For example, if s = "000111100":
    //Group 1: Three 0s (Length = 3)
    //Group 2: Four 1s (Length = 4)
    //Group 3: Two 0s (Length = 2)
    //The string can be represented by the array of counts: [3, 4, 2].
    //Why Math.min(prevCount, currCount)?
    //If you have two adjacent groups, the number of valid substrings you can form
    // between them is limited by the smaller group.
    //Looking at the transition between Group 1 (size 3) and Group 2 (size 4):
    //000 and 1111
    //You can pick 01 (1 pair)
    //You can pick 0011 (2 pairs)
    //You can pick 000111 (3 pairs)
    //You cannot pick 0001111 because you only have three 0s.
    //Therefore, the number of valid substrings formed by two adjacent groups is exactly Math.min(3, 4) = 3.
    public int countBinarySubstrings(String s) {

        int i = 1;
        int prevCount = 0;
        int currCount = 1;
        int result = 0;

        while (i < s.length()) {
            if (s.charAt(i - 1) != s.charAt(i)) {

                //Group 1 (e.g., "000"): currCount becomes 3.
                //Switch occurs: result += Math.min(0, 3).
                //The Result: 0. This is correct because you can't form a "0 and 1" substring with only "000".
                result += Math.min(prevCount, currCount); // 1. Calculate matches for the TWO groups we just finished
                prevCount = currCount;                   // 2. Current group becomes the "old" group
                currCount = 1;                           // 3. Start counting the new group from 1
            } else {
                //s[i] == s[i - 1] : When current character is equal to previous - just increment the current consecutive count.
                currCount++;
            }
            i++;
        }

        result += Math.min(prevCount, currCount);
        return result;
    }

    public int countBinarySubstringsExtraSpace(String s) {
        //We can convert the string s into an array groups that represents the length of same-character contiguous blocks
        // within the string. For example, if s = "110001111000000", then groups = [2, 3, 4, 6].
        int[] groups = new int[s.length()];
        int t = 0;
        groups[0] = 1;
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i - 1) != s.charAt(i)) {
                groups[++t] = 1;
            } else {
                groups[t]++;
            }
        }

        int ans = 0;
        for (int i = 1; i <= t; i++) {
            ans += Math.min(groups[i - 1], groups[i]);
        }
        return ans;
    }
}
