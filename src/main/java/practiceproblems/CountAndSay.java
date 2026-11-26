package practiceproblems;


/**
 * https://leetcode.com/problems/count-and-say/
 * tricky
 */
public class CountAndSay {
    public static void main(String[] args) {
        CountAndSay countAndSay = new CountAndSay();
        System.out.println(countAndSay.countAndSay(4));
    }

    //the length of the string grows by a factor called Conway’s Constant, which is approximately 1.30357

    //Memory Management: "For large $n$, the string will eventually exceed the heap size.
    //Would you like me to implement this using a standard StringBuilder (Java/C#)
    //or discuss a streaming/iterator-based approach to process the string in chunks?"

    //Large-Scale Output: "For very large $n$, returning a single massive string might crash the caller.
    //Should the API return a Stream or an Iterator of characters instead of a materialized string?"
    public String countAndSay(int n) {
        if (n <= 0) {
            return "-1";
        }
        String result = "1";

        for (int i = 1; i < n; i++) {
            result = build(result);
        }
        return result;
    }

    private String build(String result) {
        StringBuilder builder = new StringBuilder();
        int p = 0;
        while (p < result.length()) {
            char val = result.charAt(p);
            int count = 0;

            while (p < result.length() && result.charAt(p) == val) {  // note that p and val will be same in first run, to count single instance
                p++;
                count++;
            }
            builder.append(count);
            builder.append(val);
        }
        return builder.toString();
    }
}