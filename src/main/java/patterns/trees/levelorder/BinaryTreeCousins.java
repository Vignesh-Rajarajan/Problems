package patterns.trees.levelorder;

import patterns.trees.TreeNode;

import java.util.LinkedList;
import java.util.Queue;

/**
 * https://leetcode.com/problems/cousins-in-binary-tree
 */
public class BinaryTreeCousins {
    public boolean isCousins(TreeNode root, int x, int y) {
        NodeInfo xInfo = null;
        NodeInfo yInfo = null;

        Queue<NodeInfo> queue = new LinkedList<>();
        queue.offer(new NodeInfo(root, null, 0));

        while (!queue.isEmpty()) {
            NodeInfo current = queue.poll();

            // Record info if we find x or y
            if (current.node.val == x) xInfo = current;
            if (current.node.val == y) yInfo = current;

            // Optimization: If both are found, we can stop searching
            if (xInfo != null && yInfo != null) break;

            if (current.node.left != null) {
                queue.offer(new NodeInfo(current.node.left, current.node, current.depth + 1));
            }
            if (current.node.right != null) {
                queue.offer(new NodeInfo(current.node.right, current.node, current.depth + 1));
            }
        }

        // Final check based on the definition of cousins:
        // 1. Same depth
        // 2. Different parents
        return xInfo != null && yInfo != null &&
                xInfo.depth == yInfo.depth &&
                xInfo.parent != yInfo.parent;
    }

    class NodeInfo {
        TreeNode node;
        TreeNode parent;
        int depth;

        NodeInfo(TreeNode node, TreeNode parent, int depth) {
            this.node = node;
            this.parent = parent;
            this.depth = depth;
        }
    }
}