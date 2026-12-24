class Solution {
    public int[] mostCompetitive(int[] nums, int k) {
        
        List<Integer> stack = new ArrayList<>();
        int n = nums.length;
        for (int i = 0; i < n; i++) {

            while (!stack.isEmpty() &&
                   stack.get(stack.size() - 1) > nums[i] && stack.size() + (n - i) > k) {
                   stack.remove(stack.size() - 1);
            }
            stack.add(nums[i]);
        }

        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = stack.get(i);
        }
        return result;
    }
}