class Solution {
    public int solution(String[] strArr) {
        int[] count = new int[31];
        for (String str : strArr) {
            count[str.length()]++;
        }
        
        int max = 0;
        for (int i = 0; i < 31; i++) {
            if (count[i] > max) {
                max = count[i];
            }
        }
        
        return max;
    }
}