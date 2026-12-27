class Solution {

    int count;
    int ans;

    public int kthSmallest(TreeNode root, int k) {
        count = k;
        inorder(root);
        return ans;
    }

    public void inorder(TreeNode root) {

        if (root == null || count == 0)
            return;

        inorder(root.left);

        if (count == 0)
            return;

        count--;

        if (count == 0) {
            ans = root.val;
            return;
        }

        inorder(root.right);
    }
}