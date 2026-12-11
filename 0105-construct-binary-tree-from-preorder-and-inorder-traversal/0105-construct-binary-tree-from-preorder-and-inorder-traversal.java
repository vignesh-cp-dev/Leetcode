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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
    Map<Integer,Integer> map=new HashMap<>();
    for(int i=0;i<inorder.length;i++){
        map.put(inorder[i],i);
    }  
    TreeNode root=buildTree(preorder,0,preorder.length-1,inorder,0,inorder.length-1,map);
    return root;
    }
    public TreeNode buildTree(int[] preorder,int prestart,int preend,int[] inorder,int instart,int inend,Map<Integer,Integer> map){
        if(prestart>preend || instart>inend) return null;

        TreeNode root=new TreeNode(preorder[prestart]);

        int inRoot=map.get(root.val);
        int numsleft=inRoot-instart;
        root.left=buildTree(preorder,prestart+1,prestart+numsleft,inorder,instart,inRoot-1,map);
        root.right=buildTree(preorder,prestart+numsleft+1,preend,inorder,inRoot+1,inend,map);
        return root;
    }
}