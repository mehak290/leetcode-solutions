class Solution {
    int max;

    public int diameterOfBinaryTree(TreeNode root) {
        max = 0;
        height(root);
        return max;
    }

    private int height(TreeNode root) {
        if (root == null) return 0;

        int l = height(root.left);
        int r = height(root.right);

        max = Math.max(max, l + r);
        return 1 + Math.max(l, r);
    }
}