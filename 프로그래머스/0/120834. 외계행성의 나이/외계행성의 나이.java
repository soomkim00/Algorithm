class Solution {
    public String solution(int age) {
        char[] digits = String.valueOf(age).toCharArray();
        for (int i = 0; i < digits.length; i++) {
            digits[i] += 'a' - '0';
        }
        return new String(digits);
    }
}