package patterns.twopointers.converging;

import java.util.*;

/**
 * You are on a flight and wanna watch two movies during this flight.
 * You are given List<Integer> movieDurations which includes all the movie durations.
 * You are also given the duration of the flight which is d in minutes.
 * Now, you need to pick two movies and the total duration of the two movies is less than or equal to (d - 30min).
 * <p>
 * Find the pair of movies with the longest total duration and return they indexes. If multiple found, return the pair with the longest movie.
 */
public class AircraftMovieDuration {

    public static void main(String[] args) {
        int[] movie_duration1 = {90, 85, 75, 60, 120, 150, 125};
        int d1 = 250;
        int[] movie_duration2 = {90, 85, 75, 60, 155, 150, 125};
        int d2 = 250;
        int[] movie_duration3 = {90, 85, 75, 60, 120, 110, 110, 150, 125};
        int d3 = 250;
        System.out.println(Arrays.toString(get2SumClosest(movie_duration1, d1 - 30)));
        System.out.println(Arrays.toString(get2SumClosest(movie_duration2, d2 - 30)));
        System.out.println(Arrays.toString(get2SumClosest(movie_duration3, d3 - 30)));
    }

    private static int[] get2SumClosest(int[] durations, int limit) {
        int n = durations.length;
        // Step 1: Pair durations with original indices to preserve them after sorting
        int[][] movies = new int[n][2];
        for (int i = 0; i < n; i++) {
            movies[i][0] = durations[i]; // duration
            movies[i][1] = i;           // original index
        }

        // Step 2: Sort based on duration
        Arrays.sort(movies, (a, b) -> Integer.compare(a[0], b[0]));

        int left = 0, right = n - 1;
        int maxTotalDuration = -1;
        int[] result = {-1, -1};

        // Step 3: Standard Two-Pointer approach
        while (left < right) {
            int currentSum = movies[left][0] + movies[right][0];

            if (currentSum <= limit) {
                // If we found a better sum, or the same sum but a longer single movie
                if (currentSum > maxTotalDuration) {
                    maxTotalDuration = currentSum;
                    result = new int[]{movies[left][1], movies[right][1]};
                }
                // Move left to try and increase the sum
                left++;
            } else {
                // Sum is too high, decrease the right pointer
                right--;
            }
        }
        return result;
    }
}
