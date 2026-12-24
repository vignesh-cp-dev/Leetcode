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
    public TreeNode insertIntoBST(TreeNode root, int val) {
    TreeNode node=root;
    if(root==null) return new TreeNode(val);
    while(node!=null){

        if(val>node.val){
            if(node.right==null){
                node.right=new TreeNode(val);
                break;
            }
            node=node.right;
        }
        if(val<node.val){
            if(node.left==null){
                node.left=new TreeNode(val);
            break;
            }
            node=node.left;
        }

    }   
    return root;
    }
}