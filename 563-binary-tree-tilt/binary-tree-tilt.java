/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
     int totalTilt = 0;

    public int findTilt(TreeNode root) {
        calculateSum(root);
        return totalTilt;
    }

    public int calculateSum(TreeNode root) {

        // Base case
        if (root == null) {
            return 0;
        }

        // Calculate left subtree sum
        int leftSum = calculateSum(root.left);

        // Calculate right subtree sum
        int rightSum = calculateSum(root.right);

        // Calculate current node's tilt
        int tilt = Math.abs(leftSum - rightSum);

        // Add current tilt to total
        totalTilt += tilt;

        // Return total sum of current subtree
        return root.val + leftSum + rightSum;
    }
}