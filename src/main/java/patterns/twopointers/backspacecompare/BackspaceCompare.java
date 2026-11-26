package patterns.twopointers.backspacecompare;

/**
 * https://leetcode.com/problems/backspace-string-compare/
 */
class BackspaceCompare {

    public boolean backspaceCompare(String s, String t) {
        return build(s).equals(build(t));
    }

    private String build(String str) {
        StringBuilder sb = new StringBuilder();
        for (char c : str.toCharArray()) {
            if (c != '#') {
                sb.append(c);
            } else if (!sb.isEmpty()) {
                // If we see '#', remove the last character we added
                sb.deleteCharAt(sb.length() - 1);
            }
        }
        return sb.toString();
    }
}