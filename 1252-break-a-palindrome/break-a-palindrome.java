class Solution {
    public String breakPalindrome(String palindrome) {

        int n = palindrome.length();
        // A single character cannot be broken
        if (n == 1) {
            return "";
        }

        char[] arr = palindrome.toCharArray();

        // Check only the first half
        for (int i = 0; i < n / 2; i++) {
            if (arr[i] != 'a') {
                arr[i] = 'a';
                return new String(arr);
            }
        }
        // If first half contains only 'a'
        arr[n - 1] = 'b';
        return new String(arr);
    }
}