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
import java.util.*;
class Solution {
    public int maxvalue=Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
    helper(root);
    return maxvalue;
    }
    public int helper(TreeNode root){
        if(root==null) return 0;
        int left=Math.max(0,helper(root.left));
        int right=Math.max(0,helper(root.right));
        maxvalue=Math.max(maxvalue,left+right+root.val);
        return root.val+Math.max(left,right);

    }
}