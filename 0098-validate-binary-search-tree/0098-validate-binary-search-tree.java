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
    public boolean helper(TreeNode root,long minval,long maxval){
        if(root==null) return true;
        if(root.val<=minval || root.val>=maxval) return false;
        return helper(root.left,minval,root.val) && helper(root.right,root.val,maxval);
    }
    public boolean isValidBST(TreeNode root) {
    // if(root==null) return true;
    // boolean left=root.left.val<root.val;
    // if(left) isValidBST(root.left);
    // else return false;
    // boolean right=root.right.val>root.val;
    // if(right) isValidBST(root.right);
    // else return false;
    // return left&&right;
    return helper(root,Long.MIN_VALUE,Long.MAX_VALUE);
    }
}