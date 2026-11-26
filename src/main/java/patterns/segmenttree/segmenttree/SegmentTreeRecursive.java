package patterns.segmenttree.segmenttree;

public class SegmentTreeRecursive {
    private int[] tree;
    private int n;

    // Constructor to initialize and build the tree
    public SegmentTreeRecursive(int[] data) {
        if (data != null && data.length > 0) {
            this.n = data.length;
            this.tree = new int[4 * n];
            build(data, 0, 0, n - 1);
        }
    }

    // Helper method to recursively build the tree
    private void build(int[] data, int node, int start, int end) {
        if (start == end) {
            tree[node] = data[start];
            return;
        }
        int mid = start + (end - start) / 2;
        int leftNode = 2 * node + 1;
        int rightNode = 2 * node + 2;

        build(data, leftNode, start, mid);
        build(data, rightNode, mid + 1, end);
        tree[node] = Math.max(tree[leftNode], tree[rightNode]);
    }

    // Public method to update a value at a specific index
    public void update(int index, int val) {
        if (index >= 0 && index < n) {
            update(0, 0, n - 1, index, val);
        }
    }

    // Helper method to recursively execute point updates
    private void update(int node, int start, int end, int index, int val) {
        if (start == end) {
            tree[node] = val;
            return;
        }
        int mid = start + (end - start) / 2;
        int leftNode = 2 * node + 1;
        int rightNode = 2 * node + 2;

        if (index <= mid) {
            update(leftNode, start, mid, index, val);
        } else {
            update(rightNode, mid + 1, end, index, val);
        }
        tree[node] = Math.max(tree[leftNode], tree[rightNode]);
    }

    // Public method to query the maximum in range [l, r]
    public int query(int l, int r) {
        if (l < 0 || r >= n || l > r) {
            return Integer.MIN_VALUE;
        }
        return query(0, 0, n - 1, l, r);
    }

    // Helper method to recursively evaluate overlap scenarios
    private int query(int node, int start, int end, int l, int r) {
        // Scenario 1: No overlap
        if (r < start || end < l) {
            return Integer.MIN_VALUE;
        }
        // Scenario 2: Total overlap
        if (l <= start && end <= r) {
            return tree[node];
        }
        // Scenario 3: Partial overlap
        int mid = start + (end - start) / 2;
        int leftMax = query(2 * node + 1, start, mid, l, r);
        int rightMax = query(2 * node + 2, mid + 1, end, l, r);

        return Math.max(leftMax, rightMax);
    }
}
