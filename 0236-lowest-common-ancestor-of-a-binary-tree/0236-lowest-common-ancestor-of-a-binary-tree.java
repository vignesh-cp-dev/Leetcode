/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
import java.util.*;
class Solution {
    //brute force 2 pass
//     public boolean path(TreeNode root,TreeNode node,List<TreeNode> path){
//     if(root==null){
//    return false;
//     }
//   path.add(root);

//   if(root==node) return true;
//   if(path(root.left,node,path)||path(root.right,node,path)) return true;
//   path.remove(path.size()-1);
//   return false;
  
//     }
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

        // brute force
    // List<TreeNode> path1=new ArrayList<>();
    // List<TreeNode> path2=new ArrayList<>();

    // if(!path(root,p,path1)||!path(root,q,path2)) return null;
    // int i=0;
    // while(i<path1.size() && i<path2.size()){
    //     if(path1.get(i)!=path2.get(i)) break;
    //     i++;
    // }
    // return path1.get(i-1);



    //optimal
    if(root==null || root==p || root==q) return root;
    TreeNode left=lowestCommonAncestor(root.left,p,q);
    TreeNode right=lowestCommonAncestor(root.right,p,q);
    if(left==null) return right;
    else if(right==null) return left;
    else return root;
    }
}