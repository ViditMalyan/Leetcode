class Solution {
    public int arrayNesting(int[] nums) {
        int n = nums.length;
        int maxLength = 0;

        for (int i = 0; i < n; i++) {
            if (nums[i] == -1) {
                continue;
            }

            int current = i;
            int count = 0;

            while (nums[current] != -1) {
                int next = nums[current];
                nums[current] = -1;
                current = next;
                count++;
            }
            maxLength = Math.max(maxLength, count);
        }
        return maxLength;
    }
}