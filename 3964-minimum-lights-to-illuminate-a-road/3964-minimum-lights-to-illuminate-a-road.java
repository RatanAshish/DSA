class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // 1. Mark ranges illuminated by existing bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Build visibility array using prefix sum
        boolean[] visible = new boolean[n];
        int active = 0;
        for (int i = 0; i < n; i++) {
            active += diff[i];
            visible[i] = active > 0;
        }

        // 2. Greedily cover remaining dark positions
        int additional = 0;
        int i = 0;
        while (i < n) {
            if (visible[i]) {
                i++;
            } else {
                additional++;
                i += 3; // Bulb at i + 1 covers i, i + 1, i + 2
            }
        }

        return additional;
    }
}