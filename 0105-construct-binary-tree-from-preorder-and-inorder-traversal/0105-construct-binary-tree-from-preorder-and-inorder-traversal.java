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
    int idx=0;
    HashMap<Integer,Integer> map = new HashMap<>();
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for( int i=0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }
        return solve(preorder, 0 , preorder.length-1);
        
    }
    public TreeNode solve(int[] arr, int s, int e){
        if(s>e) return null;
        int val = arr[idx++];
        TreeNode root = new TreeNode(val);
        int mid = map.get(val);
        root.left = solve(arr, s, mid-1);
        root.right = solve(arr, mid+1,e);
        return root;
    }
}