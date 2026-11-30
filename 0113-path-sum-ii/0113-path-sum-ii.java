class Solution {
    List<List<Integer>> res = new ArrayList<>();

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        solve(root, targetSum, new ArrayList<>());
        return res;
    }

    void solve(TreeNode root, int sum, List<Integer> path) {
        if (root == null) return;

        path.add(root.val);

        if (root.left == null && root.right == null && sum == root.val)
            res.add(new ArrayList<>(path));

        solve(root.left, sum - root.val, path);
        solve(root.right, sum - root.val, path);

        path.remove(path.size() - 1);
    }
}