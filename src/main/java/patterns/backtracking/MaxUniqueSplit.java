package patterns.backtracking;

import java.util.HashSet;
import java.util.Set;

//https://leetcode.com/problems/split-a-string-into-the-max-number-of-unique-substrings/
public class MaxUniqueSplit {
    int max = 0;

    public int maxUniqueSplit(String s) {
        max = 0; // Reset for multiple test cases
        Set<String> set = new HashSet<>();
        dfs(s, 0, set);
        return max;
    }

    public void dfs(String s, int index, Set<String> set) {
        // --- PRUNING ---
        // If the current set size + remaining characters can't beat 'max', stop.
        if (set.size() + (s.length() - index) <= max) {
            return;
        }

        if (index >= s.length()) {
            max = Math.max(max, set.size());
            return;
        }

        for (int i = index; i < s.length(); i++) {
            String sub = s.substring(index, i + 1);
            if (!set.contains(sub)) {
                set.add(sub);
                dfs(s, i + 1, set);
                set.remove(sub);
            }
        }
    }
}
