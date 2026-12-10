class Solution {
    public int compress(char[] chars) {
        int read = 0;
        int write = 0;

        while (read < chars.length) {

            char current = chars[read];
            int count = 0;

            // Count consecutive occurrences
            while (read < chars.length &&
                   chars[read] == current) {
                count++;
                read++;
            }

            // Write the character
            chars[write++] = current;

            if (count > 1) {

                // Remember where the digits begin
                int digitStart = write;

                // Write digits in reverse order
                while (count > 0) {
                    chars[write++] = (char) ('0' + count % 10);
                    count /= 10;
                }

                // Reverse the digits
                int left = digitStart;
                int right = write - 1;

                while (left < right) {
                    char temp = chars[left];
                    chars[left] = chars[right];
                    chars[right] = temp;

                    left++;
                    right--;
                }
            }
        }
        return write;
    }
}