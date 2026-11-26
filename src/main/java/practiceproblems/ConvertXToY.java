package practiceproblems;
// Java program to find minimum
// number of steps needed to 
// convert a number x into y 
// with two operations allowed : 
// (1) multiplication with 2 
// (2) subtraction with 1. 

import java.util.LinkedList;
import java.util.Queue;

public class ConvertXToY {

    private static int minOperations(int src, int target) {
        if (src == target) return 0;

        // Using a boolean array for O(1) lookups and memory efficiency
        boolean[] visited = new boolean[1001];
        Queue<Integer> queue = new LinkedList<>();

        queue.offer(src);
        visited[src] = true;
        int steps = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();

            // Process current level (all nodes at the current 'steps' distance)
            for (int i = 0; i < size; i++) {
                int curr = queue.poll();

                if (curr == target) return steps;

                // Define operations
                int[] nextStates = {curr * 2, curr - 1};

                for (int next : nextStates) {
                    if (next > 0 && next <= 1000 && !visited[next]) {
                        visited[next] = true;
                        queue.offer(next);
                    }
                }
            }
            steps++;
        }
        return -1;
    }

    public static void main(String[] args) {
        int x = 4, y = 7;
        System.out.println("Min Operations: " + minOperations(x, y));
    }
}

