package patterns.design.general;

import java.util.List;

/*
https://algo.monster/liteproblems/251
Understand the problem:
The question itself is very easy to solve. Just several corner cases need to think of:
  -- What if the 2d vector contains empty arrays, e.g. [ ], [ ], 1 2 3 ? In this case, the next() should not output anything, but the return type is int. There the hasNext() should be more complicated in which it handles this situation.
  -- What if the 2d vector itself is empty? Again, handle it in hasNext()
*/
public class Flatten2DVector {
    private int x;
    private int y;
    private List<List<Integer>> list;

    public Flatten2DVector(List<List<Integer>> vec2d) {
        if (vec2d == null) {
            return;
        }
        this.x = 0;
        this.y = 0;
        this.list = vec2d;
    }

    public int next() {
        if (!hasNext()) {
            return -1;
        }
        int rst = list.get(x).get(y);
        // when y(column) reaches end increment row(x) and reset y
        if (y + 1 >= list.get(x).size()) {
            y = 0;
            x++;
        } else {
            y++;
        }
        return rst;
    }

    public boolean hasNext() {
        if (list == null) {
            return false;
        }
        // this condition is to check for empty rows
        while (x < list.size() && list.get(x).isEmpty()) {
            x++;
            y = 0;
        }
        if (x >= list.size()) {
            return false;
        }
        return y < list.get(x).size();
    }
}
