class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // 1. Mark all intervals illuminated by existing working bulbs using a difference array
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // 2. Compute prefix sum to know which positions are already visible,
        //    and greedily place additional bulbs from left to right.
        int active = 0;
        int additional = 0;
        int i = 0;

        while (i < n) {
            active += diff[i];
            if (active == 0) {
                // Position i is not visible.
                // Place an additional bulb at i + 1 (if in bounds), covering [i, i + 2].
                // We can skip positions i, i + 1, and i + 2.
                additional++;
                int nextPos = Math.min(n, i + 3);
                for (int j = i + 1; j < nextPos; j++) {
                    active += diff[j];
                }
                i = nextPos;
            } else {
                i++;
            }
        }

        return additional;
    }
}