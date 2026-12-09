class Solution {
    public int findKthNumber(int m, int n, int k) {
        int low = 1;
        int high = m * n;

        while (low < high) {

            int mid = low + (high - low) / 2;

            // Count elements <= mid
            int count = 0;

            for (int i = 1; i <= m; i++) {
                count += Math.min(mid / i, n);
            }

            // At least k elements are <= mid
            if (count >= k) {
                high = mid;
            }

            // Fewer than k elements are <= mid
            else {
                low = mid + 1;
            }
        }
        return low;
    }
}