package patterns.binarysearch.sortedarray;

import java.util.Arrays;

/**
 * https://leetcode.com/problems/heaters/
 * tricky
 */
public class FindHeaters {

    //Brute Force Logic
    //Iterate through every house.
    //For each house, iterate through every heater.
    //Calculate the absolute distance between the current house and the current heater.
    //Track the minimum distance found for that specific house.
    //Update the global maximum radius with that minimum distance.
    public int findRadius(int[] houses, int[] heaters) {
        //Sorting is the "secret sauce" here because it allows you to move through both arrays in a single direction.
        Arrays.sort(houses);
        Arrays.sort(heaters);

        int i = 0;
        int result = 0;

        for (int house : houses) {
            //As you stand at a house, you look at the heater you're currently assigned to (i).
            // You then look at the next heater down the street (i + 1).
            //If the next one is closer to you (or the same distance), you "discard" the current heater and move to the next one.
            //You keep moving your eyes to the next heater until you find one that is further away than the one you just looked at.
            while (i + 1 < heaters.length && Math.abs(house - heaters[i]) >= Math.abs(house - heaters[i + 1])) {
                i++;
            }

            //Why it works
            //Since the heaters are sorted, their distances to a house will generally follow a "V" shape:
            //they get smaller as you get closer to the house, and then they start getting larger as you pass the house.
            result = Math.max(result, Math.abs(house - heaters[i]));
        }

        //Houses: [10, 20]
        //Heaters: [1, 11, 21]
        //For House 10:
        //i=0 (Heater 1): Distance is 9.
        //i=1 (Heater 11): Distance is 1.
        //Is Heater 11 closer than Heater 1? Yes. We move the pointer i to 1 and "discard" Heater 1.
        //i=2 (Heater 21): Distance is 11.
        //Is Heater 21 closer than Heater 11? No. We stop. The best heater for House 10 is at index 1 (Heater 11).
        return result;
    }
}
