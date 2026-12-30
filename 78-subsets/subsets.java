class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        helper(nums, 0, ans, curr);
        return ans;
    }

    public void helper(int[] nums, int i,
                       List<List<Integer>> ans,
                       List<Integer> curr) {

        if (i == nums.length) {
            ans.add(new ArrayList<>(curr));
            return;
        }

      
        helper(nums, i + 1, ans, curr);


        curr.add(nums[i]);
        helper(nums, i + 1, ans, curr);

        
        curr.remove(curr.size() - 1);
    }
}