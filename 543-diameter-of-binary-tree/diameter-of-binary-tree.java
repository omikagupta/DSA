class Solution {
    int maxd = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        maxd = 0;
        height(root);
        return maxd;
    }

    public int height(TreeNode root) {
        if(root == null) return 0;

        int lh = height(root.left);
        int rh = height(root.right);

        maxd = Math.max(maxd, lh + rh);

        return 1 + Math.max(lh, rh);
    }
}