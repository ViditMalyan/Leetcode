class Solution {
    public int findRotateSteps(String ring, String key) {

        int n = ring.length();
        int[] prev = new int[n];
        Arrays.fill(prev, Integer.MAX_VALUE);

        prev[0] = 0;

        for (int i = 0; i < key.length(); i++) {
            int[] curr = new int[n];
            Arrays.fill(curr, Integer.MAX_VALUE);

            for (int j = 0; j < n; j++) {
                if (ring.charAt(j) != key.charAt(i)) {
                    continue;
                }
                for (int k = 0; k < n; k++) {
                    if (prev[k] == Integer.MAX_VALUE) {
                        continue;
                    }

                    int diff = Math.abs(j - k);
                    int distance = Math.min(diff, n - diff);
                    int cost = distance + 1;

                    curr[j] = Math.min(curr[j], prev[k] + cost);
                }
            }
            prev = curr;
        }

        int answer = Integer.MAX_VALUE;
        for (int cost : prev) {
            answer = Math.min(answer, cost);
        }
        return answer;
    }
}