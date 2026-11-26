package patterns.twopointers.inplacemodification;

/**
 * https://leetcode.com/problems/sort-colors/
 */
class DutchNationalFlag {
    public void sortColors(int[] nums) {
        // Pointer for where the next Red (0) should go
        int nextRed = 0;

        // Pointer for where the next Blue (2) should go
        int nextBlue = nums.length - 1;

        // The explorer/scanner moving through the array
        int current = 0;

        while (current <= nextBlue) {
            if (nums[current] == 0) {
                swap(nums, current, nextRed);
                nextRed++;
                current++;
            } else if (nums[current] == 1) {
                // White is already in the "middle," just skip it
                current++;
            } else { // nums[current] == 2
                swap(nums, current, nextBlue);
                nextBlue--;
                // Stay at 'current' to inspect the mystery swap
            }
        }
    }

    public void swap(int[] arr, int i, int j) {
        int temp = arr[j];
        arr[j] = arr[i];
        arr[i] = temp;
    }
}