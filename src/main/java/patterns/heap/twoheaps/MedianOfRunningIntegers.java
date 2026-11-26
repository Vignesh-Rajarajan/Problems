package patterns.heap.twoheaps;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 * https://leetcode.com/problems/find-median-from-data-stream/
 */
public class MedianOfRunningIntegers {


    private PriorityQueue<Integer> smallHeap; //small elements - maxHeap
    private PriorityQueue<Integer> largeHeap; //large elements - minHeap

    public MedianOfRunningIntegers() {
        smallHeap = new PriorityQueue<>(Collections.reverseOrder());
        largeHeap = new PriorityQueue<>();
    }

    public static void main(String[] args) {
        MedianOfRunningIntegers median = new MedianOfRunningIntegers();
        int[] A = {5, 15, 1, 3, 2, 8, 7, 9, 10, 6, 11, 4};
        for (int num : A) {
            median.addNum(num);
            System.out.println(median.findMedian());
        }
    }

    //This catches two things:
    //1.  If the lower half is getting too big (size difference > 1).
    //2.  **Crucially:** If the new number added to `smallHeap` is actually larger than the smallest number in `largeHeap`. If `smallHeap.peek() > largeHeap.peek()`,
    // the heaps are "out of order," so it moves the top of `smallHeap` to `largeHeap`.
    public void addNum(int num) {
        smallHeap.add(num);
        if (smallHeap.size() - largeHeap.size() > 1 || (!largeHeap.isEmpty() &&
                smallHeap.peek() > largeHeap.peek())) {
            largeHeap.add(smallHeap.poll());
        }

        //If the previous step moved an element and made the largeHeap too big, this moves one back to the smallHeap.
        if (largeHeap.size() - smallHeap.size() > 1) {
            smallHeap.add(largeHeap.poll());
        }
    }

    public double findMedian() {
        if (smallHeap.size() == largeHeap.size()) {
            return (double) (largeHeap.peek() + smallHeap.peek()) / 2;
        } else if (smallHeap.size() > largeHeap.size()) {
            return (double) smallHeap.peek();
        } else {
            return (double) largeHeap.peek();
        }
    }

}
