package patterns.greedy.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


//https://leetcode.com/problems/queue-reconstruction-by-height/description/
//questions to clarify:
//"Is a valid solution guaranteed?" * Context: If the input is [[7,1]],
// it’s impossible to satisfy because there's no one $\ge 7$

//While this solution is $O(n^2)$ due to the $O(n)$ shifts in an ArrayList, it passes because $n=2000$.
// However, in a Staff-level interview, you might mention that if $n$ were $10^5$,
// you would need a Segment Tree or Binary Indexed Tree to handle the insertions in $O(n \log n)$ time.


//Input: [[7,0], [4,4], [7,1], [5,0], [6,1], [5,2]]
// after sorting:
// [7, 0]
// [7, 1]
// [6, 1]
// [5, 0]
// [5, 2]
// [4, 4]
public class ArrangeInQueue {

    // 1.   Sort people by their height, shortest to tallest
// 2.   Iterate and put each person to the correct position 
// 2.a  When placing the shortest person, all person to his left will be taller or equal height, since you are iterating in height sorted array, so put it at a index equal to its k value 
// 2.b  When placing the next shortest person, find a position, where count of positions to the left unoccupied plus the ones where same height person is placed, is equal to its k value 
// 2.c  Keep repeating

    //Action,Resulting List,Explanation
    //"Insert [7, 0] at index 0","[[7, 0]]","First element, simple."
    //"Insert [7, 1] at index 1","[[7, 0], [7, 1]]","Placed after [7, 0]."
    //"Insert [6, 1] at index 1","[[7, 0], [6, 1], [7, 1]]","Shift! [7, 1] moves to index 2. [6, 1] now has one person ≥6 in front."
    //"Insert [5, 0] at index 0","[[5, 0], [7, 0], [6, 1], [7, 1]]","Shift! Everyone moves right. [5, 0] has zero people ≥5 in front."
    //"Insert [5, 2] at index 2","[[5, 0], [7, 0], [5, 2], [6, 1], [7, 1]]","Shift! [6, 1] and [7, 1] move right."
    //"Insert [4, 4] at index 4","[[5, 0], [7, 0], [5, 2], [6, 1], [4, 4], [7, 1]]","Final insertion. [7, 1] moves to index 5."
    public static int[][] reconstructQueue(int[][] people) {
        List<int[]> result = new ArrayList<>();
        Arrays.sort(people, (a, b) -> {
            if (a[0] == b[0]) return a[1] - b[1];
            else return b[0] - a[0];
        });

        for (int[] x : people) {
            result.add(x[1], x);
            System.out.println(Arrays.deepToString(result.toArray(new int[people.length][2])));
        }
        return result.toArray(new int[people.length][2]);
    }

    //Is this a one-time reconstruction, or is the queue dynamic?
    //Context: "If we frequently add new people to this reconstructed queue, an ArrayList would be inefficient ($O(n)$ per insert).
    //Should I optimize for subsequent modifications using a Linked List or a Balanced BST?"

    //"What are the memory constraints?"Context: "I'm planning to use an ArrayList which might involve internal array resizing.
    // Is memory highly constrained, or is the $O(n)$ space for the result acceptable?"
}