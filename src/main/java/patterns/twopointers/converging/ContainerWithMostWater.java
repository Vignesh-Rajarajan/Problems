package patterns.twopointers.converging;

/**
 * https://leetcode.com/problems/container-with-most-water/
 * tricky
 * <p>
 * "Notice that you may not slant the container": A Staff Engineer might ask why this constraint exists.
 * Does it imply we are strictly looking for the area of a rectangle, rather than a trapezoid
 */
public class ContainerWithMostWater {

    public int maxArea(int[] height) {
        if (height == null || height.length == 0) return 0;
        int i = 0;
        int j = height.length - 1;
        int result = 0;

        while (i < j) {

            int waterVol = (j - i) * Math.min(height[i], height[j]); // width * height
            result = Math.max(waterVol, result);

            //This is a Greedy Strategy. By moving the pointer at the shorter line,
            //you are effectively saying: "This short pole is currently my bottleneck.
            //Since I'm losing width anyway, I might as well gamble on finding a taller pole to replace this bottleneck."
            if (height[i] > height[j]) { // the reason we are moving lesser side is
                // j-i is going to be decreasing, so we need to
                // maintain higher side to have max value
                j--;
            } else {
                i++;
            }
        }
        return result;
    }
}
