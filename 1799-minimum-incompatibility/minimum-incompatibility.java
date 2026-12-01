class Solution {
    int n;
    int groupSize;
    int fullMask;
    int[] cost;
    int[] dp;

    public int minimumIncompatibility(int[] nums, int k) {

        n = nums.length;

        if (n % k != 0) {
            return -1;
        }

        // Check if any number appears more than k times
        Map<Integer, Integer> frequency = new HashMap<>();

        for (int num : nums) {
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);

            if (frequency.get(num) > k) {
                return -1;
            }
        }

        groupSize = n / k;
        fullMask = (1 << n) - 1;

        // Precompute the cost of every valid group
        cost = new int[1 << n];
        Arrays.fill(cost, -1);

        for (int mask = 0; mask <= fullMask; mask++) {

            if (Integer.bitCount(mask) != groupSize) {
                continue;
            }

            Set<Integer> seen = new HashSet<>();

            int min = Integer.MAX_VALUE;
            int max = Integer.MIN_VALUE;

            boolean valid = true;

            for (int i = 0; i < n; i++) {

                if ((mask & (1 << i)) != 0) {

                    if (!seen.add(nums[i])) {
                        valid = false;
                        break;
                    }
                    min = Math.min(min, nums[i]);
                    max = Math.max(max, nums[i]);
                }
            }

            if (valid) {
                cost[mask] = max - min;
            }
        }

        // Initialize DP with -1 (uncomputed states)
        dp = new int[1 << n];
        Arrays.fill(dp, -1);

        int answer = solve(0);

        return answer == Integer.MAX_VALUE ? -1 : answer;
    }

    private int solve(int mask) {

        // All elements have been distributed
        if (mask == fullMask) {
            return 0;
        }

        // Return previously calculated answer
        if (dp[mask] != -1) {
            return dp[mask];
        }

        int ans = Integer.MAX_VALUE;

        // Find the first unused element
        int first = 0;

        while ((mask & (1 << first)) != 0) {
            first++;
        }

        int firstBit = 1 << first;
        int remaining = fullMask & ~mask & ~firstBit;

        // Try all groups containing the first unused element
        for (int sub = remaining;; sub = (sub - 1) & remaining) {
            if (Integer.bitCount(sub) == groupSize - 1) {
                int group = sub | firstBit;
                if (cost[group] != -1) {
                    int nextMask = mask | group;
                    int next = solve(nextMask);
                    if (next != Integer.MAX_VALUE) {
                        ans = Math.min(ans, cost[group] + next);
                    }
                }
            }

            if (sub == 0) {
                break;
            }
        }

        // Save the answer
        dp[mask] = ans;

        return ans;

    }
}