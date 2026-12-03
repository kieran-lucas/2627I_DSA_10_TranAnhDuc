import java.util.ArrayDeque;

public class Solution {
    public boolean validateBinaryTreeNodes(int n, int[] leftChild, int[] rightChild) {
        int[] indegree = new int[n];
        for (int v = 0; v < n; v++) {
            int left = leftChild[v];
            int right = rightChild[v];
            if ((left >= 0 && ++indegree[left] > 1) || (right >= 0 && ++indegree[right] > 1)) {
                return false;
            }
        }

        int root = -1;
        for (int v = 0; v < n; v++) {
            if (indegree[v] == 0) {
                if (root != -1) {
                    return false;
                }
                root = v;
            }
        }
        if (root == -1) {
            return false;
        }

        ArrayDeque<Integer> pending = new ArrayDeque<>();
        pending.add(root);
        int seen = 0;
        while (!pending.isEmpty()) {
            int v = pending.remove();
            seen++;
            if (leftChild[v] >= 0) {
                pending.add(leftChild[v]);
            }
            if (rightChild[v] >= 0) {
                pending.add(rightChild[v]);
            }
        }
        // A separate cycle could have indegree 1 at all its vertices.
        return seen == n;
    }
}
