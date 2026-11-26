package patterns.segmenttree.fenwick;

/**
 * tricky
 *
 * https://codeforces.com/blog/entry/61364
 *
 * Fenwick trees are binary indexed trees, when asked for a range queries for an array
 * ex [1,3,4,1,2] print the sum for range (0,4), (1,2) etc.. sum, difference, product, division can be asked
 * one way is to pre-compute the prefix sums like [1,4,8,9,11]
 * when asked for sum between 0 to 4 return 9
 * when asked sum between 2 to 4 we can return sum of (0,1) - (0,4)
 * the retrieval is O(1), but if the original array is updated we need to compute
 * the prefix sum which will take O(N).
 * Fenwick tree solves this by making both get and update as O(log n)
 */
public class FenwickTree{

    // the array size is always incremented by 1, because the first entry is
// a dummy entry, the trees are arranged in set bits of each array's index
// we consider 4 pos of the bit representation

    /**
     *   FENWICK TREE (Binary Indexed Tree)
     *   Supports point update + prefix sum query, both in O(log n).
     *  Each fen[i] stores the sum of a SPECIFIC range of the original array:
     *     fen[i] = sum of arr[ (i - (i & -i)) .. (i - 1) ]   (0-indexed original)
     *   The range length is exactly (i & -i) — the value of the rightmost set bit.
     *
     * ✦ WHY i & -i ISOLATES THE RIGHTMOST SET BIT:
     *     -i is the two's complement of i, which equals (~i + 1).
     *     This flips all bits left of the rightmost set bit, so ANDing
     *     with i zeroes out everything except that rightmost set bit.
     *     Example: i=6(0110), -i=1010, i&-i = 0010 = 2
     *
     * for array [1,-7,15,9,4,2,0,10]
     * 0=>               [0/0000]                       (index/ bit val of index)
     *         /        |        \            \
     * 1=>  [1/0001]   [2/0010]   [4/0100]    [8/1000]   - level of indexes with 1 right set bit (flipping right most bit will get parent)
     *              /             /     \
     * 2=>      [3/0011]      [5/0101]  [6/0110]         - level of indexes with 2 right set bit (flipping right most bit will get parent)
     *                                    /
     * 3=>                              [7/0111]         - level of indexes with 3 right set bit (flipping right most bit will get parent)
     *
     * so from the above tree we can infer that to get to a parent node, we need to
     * remove the right most set bit
     * [7/0111] => [6/0110]=> [4/0100]=> [0/0000]
     *  and the formula for that is parent = i - (i & -i);
     *
     * before populating fenwick tree with values, calculate the prefix sum for the array
     * [1,-7,15,9,4,2,0,10]=> [1,-6,9,18,22,24,24,34] and update in its position in fenwick tree
     *
     *               [0/0000]
     *         /        |        \            \
     *   [1/0001]   [-6/0010]   [18/0100]    [34/1000]
     *              /             /     \
     *       [9/0011]      [22/0101]  [24/0110]
     *                                    /
     *                               [24/0111]
     * then we need to subtract each cell's value to its immediate parent's value,
     * while traversing (through parent )we can add parent's value to
     * get the correct ans.
     *
     * ✦ CRITICAL: We iterate from n DOWN TO 1 so that when we process index i,
     *   its parent (which is always < i) hasn't been converted yet — it still
     *   holds the prefix sum, which is what we need for the subtraction.
     *   If we iterated forward, we'd subtract an already-converted Fenwick value,
     *   producing wrong results.
     *
     * Then the tree would look like
     * we can use the above formula parent = i - (i & -i);
     *
     *               [0/0000]
     *         /        |        \            \
     *   [1/0001]   [-6/0010]   [18/0100]    [34/1000]
     *              /             /     \
     *       [15/0011]      [4/0101]  [6/0110]
     *                                    /
     *                               [0/0111]
     * in array's representation it'd look like
     * [0,1,-6,15,18,4,6,0,34]
     *
     * ✦ VERIFY — each fen[i] = sum of arr[ (i - (i&-i)) .. (i-1) ]:
     *   fen[1]=1  → arr[0..0] = 1              ✓
     *   fen[2]=-6 → arr[0..1] = 1+(-7) = -6    ✓
     *   fen[3]=15 → arr[2..2] = 15             ✓
     *   fen[4]=18 → arr[0..3] = 1-7+15+9 = 18  ✓
     *   fen[5]=4  → arr[4..4] = 4              ✓
     *   fen[6]=6  → arr[4..5] = 4+2 = 6        ✓
     *   fen[7]=0  → arr[6..6] = 0              ✓
     *   fen[8]=34 → arr[0..7] = 34             ✓
     */

    int[] fen; int[] arr;
    int n;

    public void NumArray(int[] nums) {
        arr = nums;
        n = nums.length;
        fen = new int[n+1];
        init();
    }

    public void init(){
        if(n == 0) return;

        // Step 1: Build prefix sums in fen[1..n]
        fen[1] = arr[0];
        for(int i = 1; i < n; i++){
            fen[i+1] = fen[i] + arr[i];
        }
        // Step 2: Convert prefix sums to Fenwick values (subtract parent's prefix sum)
        // ✦ Must iterate backward — parent index is always < i, so it hasn't
        //   been converted yet and still holds the prefix sum we need.
        for(int i = n; i > 0 ; i--){
            int parent = i - (i & -i);
            if(parent >= 0) fen[i] -= fen[parent];
        }
    }


    // for update we need to come from parent to children
    // to get children do opposite of i-(i&-i), which is i+(i&-i)
    // ✦ Every fen[j] where j's range overlaps index i must be updated.
    //   Starting at i and repeatedly adding (i & -i) visits exactly those nodes.
    //   This climbs UP the tree in the index space — every such j has i in its
    //   covered range [j - (j&-j) + 1 .. j].
    public void update(int i, int val) {
        int extra = val - arr[i]; // Uses arr to find the difference
        arr[i] = val;             // Updates arr for the NEXT update call
        increment(++i, extra);    // Adjusts the tree by that difference
        // we have updated the i'th val in actual arr, send ++i to update fenwick since it starts with 1 based
    }

    // ✦ sum(i) returns the prefix sum of arr[0..i-1] (i is 1-based in fenwick).
    //   At each step, fen[i] covers the range [i - (i&-i) + 1 .. i], so adding
    //   fen[i] accounts for exactly that chunk. Moving to parent = i - (i&-i)
    //   skips the already-counted range. No chunk is missed or double-counted.
    //   Time: O(log n) — each step removes one set bit.
    public int sum(int i){
        int res = 0;
        while(i > 0){
            res += fen[i];
            i = i - (i & -i);
        }
        return res;
    }

    // ✦ Propagates a delta to all fenwick nodes whose range includes index i.
    //   Time: O(log n) — each step carries into a higher bit position.
    public void increment(int i, int val){
        while(i <= n){
            fen[i] += val;
            i = i + (i & -i);
        }
    }

    // sum(1,4) => sum(0,4) - sum(0,1)
    // ✦ sum(j+1) = prefix sum of arr[0..j], sum(i) = prefix sum of arr[0..i-1]
    //   Their difference gives arr[i..j]. Time: O(log n).
    public int sumRange(int i, int j) {
        return sum(j+1) - sum(i);
    }

}