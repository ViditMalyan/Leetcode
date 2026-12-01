class Solution {
    public String customSortString(String order, String s) {
        // Count the frequency of each character
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        StringBuilder result = new StringBuilder();

        // First, add characters according to order
        for (char ch : order.toCharArray()) {

            while (freq[ch - 'a'] > 0) {
                result.append(ch);
                freq[ch - 'a']--;
            }
        }

        // Add characters that are not present in order
        for (char ch = 'a'; ch <= 'z'; ch++) {

            while (freq[ch - 'a'] > 0) {
                result.append(ch);
                freq[ch - 'a']--;
            }
        }

        return result.toString();
    }
}