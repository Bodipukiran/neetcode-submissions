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

    int res = -10000;
    public int maxPathSum(TreeNode root) {

        sol(root);

        return res;
        
    }


    private int sol(TreeNode root){

        if(root == null) return 0;

        int left = sol(root.left);
        int right = sol(root.right);

        int all = left+right+root.val;

        int one = root.val + Math.max(left, right);

        int cur = root.val;

        res = Math.max(Math.max(res, all), Math.max(one, cur));

        return Math.max(one, cur);

    }
}
