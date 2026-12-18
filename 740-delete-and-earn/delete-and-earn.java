class Solution {
    public int deleteAndEarn(int[] nums) {
     int max = 0;

        for (int num : nums) {
            max = Math.max(max, num);
        }

        int[] points = new int[max + 1];
        for (int num : nums) {
            points[num] += num;
        }

        int prev2 = points[0];
        int prev1 = 0;

        if (max >= 1) {
            prev1 = Math.max(points[0], points[1]);
        }

        for (int i = 2; i <= max; i++) {
            int take = points[i] + prev2;
            int skip = prev1;
            int current = Math.max(take, skip);
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;   
    }
}