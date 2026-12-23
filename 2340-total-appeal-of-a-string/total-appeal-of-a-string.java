import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);

        long totalAppeal = 0;
        long currentAppeal = 0;

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            currentAppeal += i - last[c];
            totalAppeal += currentAppeal;
            last[c] = i;
        }

        return totalAppeal;
    }
}