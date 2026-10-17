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
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> inorder = new ArrayList<Integer>();
        Stack<TreeNode> stack= new Stack<TreeNode>();
        TreeNode node= root;
        while(true){
            if(node!=null){
                stack.push(node);
                node= node.left;
            }
            //node==null
            else {
                if(stack.isEmpty()){
                    break;
                }
                node=stack.pop();
                inorder.add(node.val);
                node=node.right;
            } 
        }
        return inorder;
    }
}
 //       inorder(root, ans);
  //      return ans;
 //   }
 //   void inorder(TreeNode root, List<Integer> ans){
 //       if(root==null){
 //           return;
  //      }
  //  inorder(root.left, ans);
 //   ans.add(root.val);
 //   inorder(root.right, ans);
 