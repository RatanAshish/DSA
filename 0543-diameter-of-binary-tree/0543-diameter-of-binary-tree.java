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
    public int diameterOfBinaryTree(TreeNode root) {
        int[] res= new int[1];
        solve(root,res);
        return res[0]-1;
    }
    static int solve(TreeNode root, int[] res){
        if(root==null) return 0;
        //find left and right heigth
        int l= solve(root.left,res);
        int r= solve(root.right,res);
          //Calculate temporary answer
        int temp= 1+Math.max(l,r);
        int ans= Math.max(temp,1+l+r);
        res[0]= Math.max(res[0],ans);
        return temp;
    }
}