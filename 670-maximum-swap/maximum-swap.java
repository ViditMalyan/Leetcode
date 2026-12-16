class Solution {
    public int maximumSwap(int num) {
        
        char[] digits = String.valueOf(num).toCharArray();

        // Store the last occurrence of each digit
        int[] last = new int[10];

        for (int i = 0; i < digits.length; i++) {
            last[digits[i] - '0'] = i;
        }

        // Find the first position that can be improved
        for (int i = 0; i < digits.length; i++) {
            int currentDigit = digits[i] - '0';
            // Look for a larger digit, starting from 9
            for (int d = 9; d > currentDigit; d--) {
                // Check if that digit occurs to the right
                if (last[d] > i) {
                    // Swap the current digit with its rightmost occurrence
                    char temp = digits[i];
                    digits[i] = digits[last[d]];
                    digits[last[d]] = temp;

                    return Integer.parseInt(new String(digits));
                }
            }
        }
        // No beneficial swap was found
        return num; 
    }
}