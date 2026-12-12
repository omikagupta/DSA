class Solution {
    public boolean isAnagram(String s, String t) {
        char [] freq = new char[26];
        if(s.length() != t.length()) return false;
        for(char ch:s.toCharArray()){
           freq[ch-'a']++;
        }
      for(char ts:t.toCharArray()){
        freq[ts-'a']--;
      }
 for(int count:freq){
    if(count != 0) return false;
 }
 return true;

    }
}