package patterns.dp.intervaldp;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//https://leetcode.com/problems/different-ways-to-add-parentheses/
public class DifferentWaysToAddParenthesis {
    // Memoization map to store results of previously calculated expressions
    private Map<String, List<Integer>> memo = new HashMap<>();

    public List<Integer> diffWaysToCompute(String expression) {
        // If we've seen this expression before, return the cached result
        if (memo.containsKey(expression)) {
            return memo.get(expression);
        }

        List<Integer> results = new ArrayList<>();

        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);

            // If the character is an operator, split and solve recursively
            if (c == '+' || c == '-' || c == '*') {
                List<Integer> left = diffWaysToCompute(expression.substring(0, i));
                List<Integer> right = diffWaysToCompute(expression.substring(i + 1));

                for (int l : left) {
                    for (int r : right) {
                        if (c == '+') results.add(l + r);
                        else if (c == '-') results.add(l - r);
                        else results.add(l * r);
                    }
                }
            }
        }

        // Base case: If no operators were found, the expression is just a number
        if (results.isEmpty()) {
            results.add(Integer.parseInt(expression));
        }

        // Cache the result before returning
        memo.put(expression, results);
        return results;
    }
}