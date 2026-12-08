class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        // Empty prefix has sum 0
        map.put(0, 1);

        int prefixSum = 0;
        int count = 0;

        for (int num : nums) {

            // Odd = 1, Even = 0
            if (num % 2 != 0) {
                prefixSum++;
            }

            // Find earlier prefix sums
            // that make the difference equal to k
            count += map.getOrDefault(prefixSum - k, 0);

            // Store the current prefix sum
            map.put( prefixSum, map.getOrDefault(prefixSum, 0) + 1 );
        }
        return count;
    }
}