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
    int indx;
    HashMap<Integer, Integer> map = new HashMap<>();
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        indx=postorder.length-1;
        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }
        return solve(inorder, postorder, 0, postorder.length-1);
    }
    public TreeNode solve(int[] in, int[] post, int s, int e){
        if(s>e) return null;
        int val = post[indx--];
        int mid=map.get(val);
        TreeNode root = new TreeNode(val);
        root.right= solve(in, post, mid+1,e);
        root.left = solve(in,post,s,mid-1);
        return root;
    }
}