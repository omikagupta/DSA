class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        // ASCII lookup table: canMap[oldChar][newChar]
        boolean[][] canMap = new boolean[128][128];
        
        // Any character can match itself without replacement
        for (int i = 0; i < 128; i++) {
            canMap[i][i] = true;
        }
        
        // Record all valid one-way mappings
        for (char[] m : mappings) {
            canMap[m[0]][m[1]] = true;
        }
        
        int n = s.length();
        int m = sub.length();
        
        // Check every possible starting index in s
        for (int i = 0; i <= n - m; i++) {
            boolean match = true;
            for (int j = 0; j < m; j++) {
                char subChar = sub.charAt(j);
                char sChar = s.charAt(i + j);
                
                if (!canMap[subChar][sChar]) {
                    match = false;
                    break;
                }
            }
            if (match) {
                return true;
            }
        }
        
        return false;
    }
}