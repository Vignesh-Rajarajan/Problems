package practiceproblems.sweepline;

import java.util.*;

/**
 * <a href="https://leetcode.com/problems/number-of-flowers-in-full-bloom/">...</a>
 * <p>
 * one of the trick involved in computing rage queries over prefix sum is use the given query index to calculate the prefix-sum for ex
 * <p>
 * if queries are from index (1 , 5) value is 4 and from index (3,7) value is 6, then the prefix array would look like
 * [0,5,0,6,0,0,-5,0,0,-6,0,0] => when prefix sum is calculated then the array would get transformed to [0,5,5,11,11,11,6,6,6,0,0,0]
 * the advantage is update query run time is O(1) as we are touching the specific index at that point, when get query comes we have to traverse the array and it's complexity is O(N)
 * <p>
 * we can improve the above array storage space by removing 0 entries with the help of sparse array(a simple hashmap to store index and value at that place)
 */
public class FlowerBloomSparseArray {

    //Time complexity: m*n where m is the number of people and n is the number of flowers
    //Space complexity: O(m) for the result array
    public int[] fullBloomFlowersBrute(int[][] flowers, int[] people) {
        int m = people.length;
        int[] res = new int[m];

        for (int i = 0; i < m; i++) {
            int count = 0;
            for (int[] flower : flowers) {
                if (flower[0] <= people[i] && people[i] <= flower[1]) {
                    count++;
                }
            }
            res[i] = count;
        }

        return res;
    }

    public int[] fullBloomFlowers(int[][] flowers, int[] people) {
        List<int[]> events = new ArrayList<>();
        for (int[] f : flowers) {
            events.add(new int[]{f[0], 1});
            //{start, 1}: A flower opens (count increases).
            //{end + 1, -1}: A flower withers (count decreases).
            // We use end + 1 because the flower is still in bloom on the end day.
            events.add(new int[]{f[1] + 1, -1});
        }

        Collections.sort(events, (a, b) -> a[0] - b[0]);
        int[][] queries = new int[people.length][2];
        for (int i = 0; i < people.length; i++) {
            queries[i] = new int[]{people[i], i};
        }
        //Why do we need to sort the people array?
        //This is the most critical part of this specific implementation.
        // If you didn't sort the people, the algorithm would be much slower. Here is why:
        //1. The "Single Pass" Efficiency
        //Notice the while loop inside the for loop.
        // The pointer j (which tracks which event we are currently looking at) never resets to zero.
        //If Person A arrives at time 10, you process all events up to time 10.
        //If the next person, Person B, arrives at time 20, you continue from where you left off (time 10) and process events up to time 20.
        Arrays.sort(queries, (a, b) -> Integer.compare(a[0], b[0]));

        int[] res = new int[people.length];
        int count = 0, j = 0;
        for (int[] query : queries) {
            int time = query[0], index = query[1];
            while (j < events.size() && events.get(j)[0] <= time) {
                count += events.get(j)[1];
                j++;
            }
            res[index] = count;
        }
        return res;
    }

    public int[] fullBloomFlowersEff(int[][] flowers, int[] persons) {
        int n = persons.length;
        int[] result = new int[n];

        TreeMap<Integer, Integer> treeMap = new TreeMap<>();
        for (int i = 0; i < flowers.length; i++) {
            treeMap.put(flowers[i][0], treeMap.getOrDefault(flowers[i][0], 0) + 1);
            //{start, 1}: A flower opens (count increases).
            //{end + 1, -1}: A flower withers (count decreases).
            // We use end + 1 because the flower is still in bloom on the end day.
            treeMap.put(flowers[i][1] + 1, treeMap.getOrDefault(flowers[i][1] + 1, 0) - 1);
        }

        TreeMap<Integer, Integer> sum = new TreeMap<>();
        int prev = 0;
        for (Map.Entry<Integer, Integer> entry : treeMap.entrySet()) {
            prev += entry.getValue();
            sum.put(entry.getKey(), prev);
        }
        for (int i = 0; i < n; i++) {
            Map.Entry<Integer, Integer> entry = sum.floorEntry(persons[i]);
            if (entry != null)
                result[i] = entry.getValue();
        }
        return result;
    }
}
