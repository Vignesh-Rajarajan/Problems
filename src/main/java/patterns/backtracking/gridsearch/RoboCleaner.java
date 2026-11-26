package patterns.backtracking.gridsearch;

import java.util.HashSet;
import java.util.Set;


public class RoboCleaner {
    // Standard directions: 0: up, 1: right, 2: down, 3: left
    private static final int[][] DIRECTIONS = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};
    private Set<String> visited = new HashSet<>();
    private Robot robot;

    public void cleanRoom(Robot robot) {
        this.robot = robot;
        backtrack(0, 0, 0);
    }

    private void backtrack(int r, int c, int d) {
        // 1. Mark and Clean
        visited.add(r + "," + c);
        robot.clean();

        // 2. Explore all 4 directions starting from the current orientation
        for (int i = 0; i < 4; ++i) {
            int newD = (d + i) % 4;
            int newR = r + DIRECTIONS[newD][0];
            int newC = c + DIRECTIONS[newD][1];

            if (!visited.contains(newR + "," + newC) && robot.move()) {
                backtrack(newR, newC, newD);
                // 3. Backtrack: Return to previous cell and original orientation
                goBack();
            }

            // Turn the robot to the next direction for the next iteration
            robot.turnRight();
        }
    }

    private void goBack() {
        robot.turnRight();
        robot.turnRight();
        robot.move();
        robot.turnRight();
        robot.turnRight();
    }

    interface Robot {
        // Returns true if the cell in front is open and robot moves into the cell.
        // Returns false if the cell in front is blocked and robot stays in the current cell.
        public boolean move();

        // Robot will stay in the same cell after calling turnLeft/turnRight.
        // Each turn will be 90 degrees.
        public void turnLeft();

        public void turnRight();

        // Clean the current cell.
        public void clean();
    }
}
