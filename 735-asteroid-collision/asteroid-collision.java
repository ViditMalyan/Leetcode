class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();

        for (int asteroid : asteroids) {
            boolean alive = true;
            // Collision is possible only when:
            // stack top moves right and current asteroid moves left
            while (alive && asteroid < 0 &&
                   !stack.isEmpty() && stack.peek() > 0) {
                if (stack.peek() < Math.abs(asteroid)) {
                    // Stack's asteroid is smaller, so it explodes
                    stack.pop();
                } else if (stack.peek() == Math.abs(asteroid)) {
                    // Both asteroids explode
                    stack.pop();
                    alive = false;
                } else {
                    // Current asteroid is smaller, so it explodes
                    alive = false;
                }
            }

            // Add the asteroid only if it survived
            if (alive) {
                stack.push(asteroid);
            }
        }

        // Convert stack into the result array
        int[] result = new int[stack.size()];

        for (int i = 0; i < stack.size(); i++) {
            result[i] = stack.get(i);
        }

        return result;
    }
}