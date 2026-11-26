package patterns.twopointers.converging;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * https://leetcode.com/discuss/interview-question/373202
 * Given 2 lists a and b. Each element is a pair of integers where the first integer represents the unique id and the second integer represents a value.
 * Your task is to find an element from a and an element form b such that the sum of their values is less or equal to target and as close to target as possible.
 * Return a list of ids of selected elements. If no pair is possible, return an empty list.
 * <p>
 * a = [[1, 2], [2, 4], [3, 6]]
 * b = [[1, 2]]
 * target = 7
 * <p>
 * Output: [[2, 1]]
 * <p>
 * Explanation:
 * There are only three combinations [1, 1], [2, 1], and [3, 1], which have a total sum of 4, 6 and 8, respectively.
 * Since 6 is the largest sum that does not exceed 7, [2, 1] is the optimal pair.
 */

//Time Complexity: $O(N \log N + M \log M)$ due to sorting, where $N$ and $M$ are the lengths of the two lists.
// The two-pointer walk is $O(N + M)$.
public class AircraftOptimization {

    public static void main(String[] args) {
        AircraftOptimization aircraft = new AircraftOptimization();
        List<List<Integer>> returnList = new ArrayList<>();
        returnList.add(new ArrayList<>(Arrays.asList(1, 2000)));
        returnList.add(new ArrayList<>(Arrays.asList(2, 3000)));
        returnList.add(new ArrayList<>(Arrays.asList(3, 4000)));
        returnList.add(new ArrayList<>(Arrays.asList(4, 5000)));
        List<List<Integer>> forwardList = new ArrayList<>();
        forwardList.add(new ArrayList<>(Arrays.asList(1, 3000)));
        forwardList.add(new ArrayList<>(Arrays.asList(2, 5000)));
        forwardList.add(new ArrayList<>(Arrays.asList(3, 7000)));
        forwardList.add(new ArrayList<>(Arrays.asList(4, 10000)));
        List<List<Integer>> calculateOptimalRoute = aircraft.calculateOptimalRoute(forwardList, returnList, 10000);
        System.out.println(calculateOptimalRoute);
    }

    public List<List<Integer>> calculateOptimalRoute(List<List<Integer>> forwardList,
                                                     List<List<Integer>> returnList, int capacity) {
        // 1. Sort both lists by distance (index 1)
        forwardList.sort(Comparator.comparingInt(a -> a.get(1)));
        returnList.sort(Comparator.comparingInt(a -> a.get(1)));

        List<List<Integer>> result = new ArrayList<>();
        int maxDistance = -1;
        int i = 0;
        int j = returnList.size() - 1;

        // 2. Standard Two-Pointer search
        while (i < forwardList.size() && j >= 0) {
            int currentSum = forwardList.get(i).get(1) + returnList.get(j).get(1);

            if (currentSum > capacity) {
                // Too heavy, decrease return distance
                j--;
            } else {
                // This sum is valid (<= capacity)
                if (currentSum >= maxDistance) {
                    if (currentSum > maxDistance) {
                        maxDistance = currentSum;
                        result.clear(); // Found a strictly better sum, wipe old results
                    }

                    // Add the current pair
                    result.add(Arrays.asList(forwardList.get(i).getFirst(), returnList.get(j).getFirst()));

                    // CRITICAL: Check for duplicate distances in returnList
                    // If there are other return routes with the same distance as returnList[j],
                    // they must also be added for the current forwardList[i].
                    int tempJ = j - 1;
                    while (tempJ >= 0 && returnList.get(tempJ).get(1).equals(returnList.get(j).get(1))) {
                        result.add(Arrays.asList(forwardList.get(i).getFirst(), returnList.get(tempJ).getFirst()));
                        tempJ--;
                    }
                }
                // Move forward to try and find a larger sum
                i++;
            }
        }
        return result;
    }
}
