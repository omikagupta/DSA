class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder prefix = new StringBuilder();
        
        for (String word : words) {
            prefix.append(word);
            
            // If the current concatenated string matches s, return true
            if (prefix.length() == s.length()) {
                return prefix.toString().equals(s);
            }
            
            // If it exceeds s's length, it can never match s
            if (prefix.length() > s.length()) {
                return false;
            }
        }
        
        return false;
    }
}