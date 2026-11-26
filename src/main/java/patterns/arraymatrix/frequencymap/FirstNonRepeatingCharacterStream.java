package patterns.arraymatrix.frequencymap;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * https://www.interviewbit.com/problems/first-non-repeating-character-in-a-stream-of-characters/
 */
public class FirstNonRepeatingCharacterStream {
    private final Set<Character> repeated = new HashSet<>();
    private final Map<Character, Node> charToNodeMap = new HashMap<>();
    private final DoublyLinkedList dll = new DoublyLinkedList();

    public static void main(String[] args) {
        String vals = "jpxvxivxkkthvpqhhhjuzhkegnzqriokhsgea";
        FirstNonRepeatingCharacterStream solution = new FirstNonRepeatingCharacterStream();
        System.out.println("ans:: " + solution.solveEfficient(vals));
    }

    public String solve(String stream) {
        StringBuilder result = new StringBuilder();

        for (char c : stream.toCharArray()) {
            processCharacter(c);

            // If list is empty, append '#' or a placeholder;
            // otherwise, the head of the DLL is our first non-repeater.
            result.append(dll.isEmpty() ? "#" : dll.getHeadValue());
        }

        return result.toString();
    }

    private void processCharacter(char c) {
        // Case 1: Character has appeared more than twice (already handled)
        if (repeated.contains(c)) {
            return;
        }

        // Case 2: Character is repeating for the first time
        if (charToNodeMap.containsKey(c)) {
            dll.remove(charToNodeMap.get(c));
            charToNodeMap.remove(c);
            repeated.add(c);
        }
        // Case 3: Character is brand new
        else {
            Node newNode = dll.addLast(c);
            charToNodeMap.put(c, newNode);
        }
    }

    /**
     * A = "abacaba"
     * +------+------+---------------------+-----------+-----------------------------------+---------+
     * | Step | Char | Tally (charCounts)  | Index (j) | Action Taken                      | Result  |
     * +------+------+---------------------+-----------+-----------------------------------+---------+
     * |  0   |  a   | a:1                 |  0 (a)    | 'a' is unique; j stays at 0.      | a       |
     * +------+------+---------------------+-----------+-----------------------------------+---------+
     * |  1   |  b   | a:1, b:1            |  0 (a)    | 'a' is still unique; j stays.     | aa      |
     * +------+------+---------------------+-----------+-----------------------------------+---------+
     * |  2   |  a   | a:2, b:1            |  1 (b)    | 'a' repeated! j moves to index 1. | aab     |
     * +------+------+---------------------+-----------+-----------------------------------+---------+
     * |  3   |  c   | a:2, b:1, c:1       |  1 (b)    | 'b' is unique; j stays at 1.      | aabb    |
     * +------+------+---------------------+-----------+-----------------------------------+---------+
     * |  4   |  a   | a:3, b:1, c:1       |  1 (b)    | 'b' is unique; j stays at 1.      | aabbb   |
     * +------+------+---------------------+-----------+-----------------------------------+---------+
     * |  5   |  b   | a:3, b:2, c:1       |  3 (c)    | 'b' repeated! j moves to index 3. | aabbbc  |
     * +------+------+---------------------+-----------+-----------------------------------+---------+
     * |  6   |  a   | a:4, b:2, c:1       |  3 (c)    | 'c' is unique; j stays at 3.      | aabbbcc |
     * +------+------+---------------------+-----------+-----------------------------------+---------+
     */
    public String solveEfficient(String A) {
        int[] counts = new int[26];
        int firstUniqueIdx = 0; // The 'j' pointer
        char[] chars = A.toCharArray();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < chars.length; i++) {
            // 1. Record the new arrival
            counts[chars[i] - 'a']++;

            // 2. Move the 'spotlight' forward if the current candidate is no longer unique
            // We also move it if the spotlight is pointing at a character that hasn't appeared yet
            while (firstUniqueIdx <= i && counts[chars[firstUniqueIdx] - 'a'] > 1) {
                firstUniqueIdx++;
            }

            // 3. Check if the spotlight found a valid candidate
            if (firstUniqueIdx <= i) {
                result.append(chars[firstUniqueIdx]);
            } else {
                result.append('#');
            }
        }

        return result.toString();
    }

    private static class Node {
        char val;
        Node prev, next;

        Node(char val) {
            this.val = val;
        }
    }

    private static class DoublyLinkedList {
        private final Node head = new Node('0'); // Dummy head
        private final Node tail = new Node('0'); // Dummy tail

        DoublyLinkedList() {
            head.next = tail;
            tail.prev = head;
        }

        Node addLast(char val) {
            Node newNode = new Node(val);
            Node last = tail.prev;

            last.next = newNode;
            newNode.prev = last;
            newNode.next = tail;
            tail.prev = newNode;
            return newNode;
        }

        void remove(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }

        char getHeadValue() {
            return head.next.val;
        }

        boolean isEmpty() {
            return head.next == tail;
        }
    }
}



