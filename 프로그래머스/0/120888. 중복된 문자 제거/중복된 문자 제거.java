class Solution {
    public String solution(String my_string) {
        StringBuilder sb = new StringBuilder(my_string.length());
        
        boolean[] seen = new boolean[128]; // ASCII 범위, 기본값 false
        for (int i = 0; i < my_string.length(); i++) {
            char c = my_string.charAt(i);
            if (!seen[c]) {
                sb.append(c);
                seen[c] = true;
            }
        }
        return sb.toString();
    }
}