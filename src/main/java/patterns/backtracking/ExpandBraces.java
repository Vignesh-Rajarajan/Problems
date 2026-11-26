package patterns.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ExpandBraces {

    //Time complexity: O ( N ⋅ 3 ^N / 7 )
    public String[] expand(String s) {
        //Example Input: "{a,b}c{d,e}"
        // after this step it'd look like
        //[
        //  ["a", "b"],    // Block 0: The first choice
        //  ["c"],         // Block 1: A static "must-have"
        //  ["d", "e"]     // Block 2: The second choice
        //]
        List<String[]> blocks = parseStringIntoBlocks(s);
        List<String> results = new ArrayList<>();

        // Start building combinations from the first block (index 0)
        backtrack(0, blocks, new StringBuilder(), results);

        Collections.sort(results);
        return results.toArray(new String[0]);
    }

    private void backtrack(int index, List<String[]> blocks, StringBuilder currentPath, List<String> results) {
        // Base Case: If we've processed all blocks, we've formed one full string
        if (index == blocks.size()) {
            results.add(currentPath.toString());
            return;
        }

        // Recursive Step: Try every option in the current block
        for (String option : blocks.get(index)) {
            // 1. "Add": Append the current option to our building string
            currentPath.append(option);

            // 2. "Dive": Move to the next block of options
            backtrack(index + 1, blocks, currentPath, results);

            // 3. "Remove": Delete the option we just added to try the next one in this block
            // This is the backtracking step!
            currentPath.setLength(currentPath.length() - option.length());
        }
    }

    //If it sees a {: It finds the matching } and grabs everything inside.
    // It splits that content by commas (the "options") and adds them as a String[] to our list.
    //If it sees regular text: It grabs all the text until the next { (or the end of the string).
    // Since there is only one choice for this part, it adds it as a String[] containing just that one word.
    private List<String[]> parseStringIntoBlocks(String s) {
        List<String[]> blocks = new ArrayList<>();
        int i = 0;
        while (i < s.length()) {
            if (s.charAt(i) == '{') {
                int end = s.indexOf('}', i);
                String content = s.substring(i + 1, end);
                String[] options = content.split(",");
                Arrays.sort(options); // Sorting here helps keep results organized
                blocks.add(options);
                i = end + 1;
            } else {
                int nextBrace = s.indexOf('{', i);
                String content = (nextBrace == -1) ? s.substring(i) : s.substring(i, nextBrace);
                blocks.add(new String[]{content});
                i = (nextBrace == -1) ? s.length() : nextBrace;
            }
        }
        return blocks;
    }
}
