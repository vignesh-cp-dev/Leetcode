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
    // public TreeNode insert(TreeNode root,int val){
    //     if(root==null) return new TreeNode(val);
    //     TreeNode curr=root;
    //     while(true)
    //     {
    //         if(val<curr.val){
    //             if(curr.left==null){
    //                 curr.left=new TreeNode(val);
    //                 break;
    //             }
    //             curr=curr.left;
    //         }
    //             else{
    //             if(curr.right==null){
    //                 curr.right=new TreeNode(val);
    //                 break;
    //             }
    //             curr=curr.right;
    //             }
    //         }
        
    //     return root;
    // }

    public TreeNode helper(int[] preorder,int bound,int[] i){
        if(i[0]==preorder.length || preorder[i[0]]>bound) return null;
        TreeNode root=new TreeNode(preorder[i[0]++]);
        root.left=helper(preorder,root.val,i);
        root.right=helper(preorder,bound,i);
        return root;
    }
    public TreeNode bstFromPreorder(int[] preorder) {
    // if(preorder==null || preorder.length==0) return null;
    // TreeNode root=new TreeNode(preorder[0]);
    // for(int i=1;i<preorder.length;i++){
    //     insert(root,preorder[i]);
    // }
    // return root;
    return helper(preorder,Integer.MAX_VALUE,new int[]{0});
    }
}