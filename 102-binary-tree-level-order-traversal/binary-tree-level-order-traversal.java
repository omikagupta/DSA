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
    public List<List<Integer>> levelOrder(TreeNode root) {

List<List<Integer>> ans = new ArrayList<>();
if(root == null) return ans;
 Queue<TreeNode> q = new LinkedList<>();
q.offer(root);
while(!q.isEmpty()){
    int size=q.size();
    List<Integer> curr = new ArrayList<>();
    while(size>0){
        TreeNode polly=q.poll();
        curr.add(polly.val);
        if(polly.left != null){
            q.offer(polly.left);
        }
        if(polly.right != null){
            q.offer(polly.right);
        }
        size--;

    }
    ans.add(curr);
}
return ans;
    }
}