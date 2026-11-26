package patterns.backtracking;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * https://leetcode.com/problems/word-break-ii/
 * tricky WordBreak
 */
public class WordBreakII {
    private Set<String> wordSet;
    private List<String> res;

    public List<String> wordBreak(String s, List<String> wordDict) {
        wordSet = new HashSet<>(wordDict);
        res = new ArrayList<>();
        List<String> cur = new ArrayList<>();
        backtrack(s, 0, cur);
        return res;
    }

    private void backtrack(String s, int i, List<String> cur) {
        if (i == s.length()) {
            res.add(String.join(" ", cur));
            return;
        }

        //int j = i: This says, "Start looking at the string exactly where the last word ended."
        //If you just finished the word "cat," your next search starts at the very next letter.
        for (int j = i; j < s.length(); j++) {
            //String w = s.substring(i, j + 1): This is the "slicing" action.
            // It grabs a chunk of the string starting from your current position i up to the current letter j.
            String w = s.substring(i, j + 1);
            if (wordSet.contains(w)) {
                cur.add(w);
                backtrack(s, j + 1, cur);
                cur.removeLast();
            }
        }
    }
}