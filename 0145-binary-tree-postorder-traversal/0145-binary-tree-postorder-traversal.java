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
//class Solution {
 //   public List<Integer> postorderTraversal(TreeNode root) {
 //       List<Integer> ans = new ArrayList<>();
 //       postorder(root, ans);
 //       return ans;
 //       
  //  }
  //  void postorder(TreeNode root, List<Integer> ans){
  //      if(root==null){
 //           return;
   //     }
     //   postorder(root.left, ans);
       // postorder(root.right, ans);
     //   ans.add(root.val);
    //}
//}
class Solution {
    public List<Integer> postorderTraversal(TreeNode root){
        List<Integer> postorder= new ArrayList<Integer>();
        if(root==null){
            return postorder;
        }
        Stack<TreeNode> s1= new Stack<>();
        Stack<TreeNode> s2= new Stack<>();
        s1.push(root);
        while(!s1.isEmpty()){
            TreeNode node= s1.pop();
            s2.push(node);
            if(node.left!=null){
                s1.push(node.left);
            }
            if(node.right!=null){
                s1.push(node.right);
            }
        }
        while(!s2.isEmpty()){
            postorder.add(s2.pop().val);
        }
        return postorder;
    }
}