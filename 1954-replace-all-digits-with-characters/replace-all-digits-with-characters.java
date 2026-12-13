class Solution {
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();
        
        for (int i = 1; i < chars.length; i += 2) {
            // Convert digit char to int ('0' has ASCII 48) and add to previous char
            chars[i] = (char) (chars[i - 1] + (chars[i] - '0'));
        }
        
        return new String(chars);
    }
}