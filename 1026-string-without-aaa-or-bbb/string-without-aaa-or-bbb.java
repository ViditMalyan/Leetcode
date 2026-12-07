class Solution {
    public String strWithout3a3b(int a, int b) {
        
        StringBuilder result = new StringBuilder();

        while (a > 0 || b > 0) {
            if (a > b) {
                // Add 'a' once
                result.append('a');
                a--;

                // Add another 'a' if it is still more frequent
                if (a > b) {
                    result.append('a');
                    a--;
                }

                // Separate consecutive 'a's with 'b'
                if (b > 0) {
                    result.append('b');
                    b--;
                }

            } else {

                // Add 'b' once
                result.append('b');
                b--;

                // Add another 'b' if it is still more frequent
                if (b > a) {
                    result.append('b');
                    b--;
                }

                // Separate consecutive 'b's with 'a'
                if (a > 0) {
                    result.append('a');
                    a--;
                }
            }
        }
        return result.toString();
    }
}