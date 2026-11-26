package patterns.slidingwindow.charfrequency;

import java.util.*;

/**
 * https://leetcode.com/problems/find-all-anagrams-in-a-string/
 */
public class FindAllAnagram {
    public static List<Integer> findAnagrams(String s, String p) {
        Map<Character, Integer> map = new HashMap<>();
        for (char ch : p.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        int counter = map.size();

        int start = 0;
        int end = 0;
        List<Integer> result = new ArrayList<>();
        //. The "Hungry" Phase (Outer Loop)
        //Think of the outer loop (end) as a vacuum. It keeps moving right, sucking up characters.
        // It doesn't care if the window gets too big; it only cares about one thing:
        // "Do I have all the characters required for the anagram?"
        //If p is "abc", the outer loop might suck up "abccde".
        //At this point, counter becomes 0 because you have an 'a', a 'b', and at least one 'c'.
        //But "abccde" is not an anagram. It’s too long and has "extra" junk.
        while (end < s.length()) {
            char temp = s.charAt(end);
            if (map.containsKey(temp)) {
                map.put(temp, map.get(temp) - 1);
                if (map.get(temp) == 0) counter--;
            }
            end++;

            //2. The "Refining" Phase (Inner Loop)
            //Now that counter == 0, you know the required characters are somewhere inside your current window.
            //The inner loop (start) starts shrinking the window from the left to get rid of the "extra" characters.
            //It keeps shrinking as long as the window is "valid" (counter == 0).
            //This is where we check the length.
            while (counter == 0) {
                char begin = s.charAt(start);
                if (map.containsKey(begin)) {
                    map.put(begin, map.get(begin) + 1);
                    if (map.get(begin) > 0) counter++;
                }

                //Why the Result is inside the while loop:
                //Imagine s = "aaabc" and p = "abc".
                //The outer loop moves until end reaches the last character. The window is now "aaabc".
                //counter is 0 because you have 'a', 'b', and 'c'.
                //But the length is 5, not 3. You haven't found the anagram yet.
                //The inner loop starts moving start to drop the extra 'a's.
                //It drops the first 'a'. Window is "aabc". counter is still 0. Length is 4.
                //It drops the second 'a'. Window is "abc". counter is still 0. Length is 3!
                //NOW the condition end - start == p.length() is met, and we add the result.
                if (end - start == p.length()) {
                    result.add(start);
                }
                start++;
            }
        }

        return result;
    }

    public List<Integer> findAnagramsBrute(String s, String p) {
        List<Integer> result = new ArrayList<>();
        int n = s.length();
        int m = p.length();

        if (n < m) return result;

        // Sort p once to use for comparisons
        char[] pArr = p.toCharArray();
        Arrays.sort(pArr);
        String sortedP = new String(pArr);

        // Check every possible substring of length m
        for (int i = 0; i <= n - m; i++) {
            String sub = s.substring(i, i + m);
            char[] subArr = sub.toCharArray();
            Arrays.sort(subArr);

            if (new String(subArr).equals(sortedP)) {
                result.add(i);
            }
        }

        return result;
    }
}
