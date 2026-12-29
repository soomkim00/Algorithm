class Solution {
    public int[] solution(int[] arr) {
        int tempLen = arr.length;
        int len = 1;
        while (tempLen > len) {
            len *= 2;
        }
        
        if (len == tempLen) {
            return arr;
        }
        
        int[] answer = new int[len];
        int idx = 0;
        for (;idx < tempLen; idx++) {
            answer[idx] = arr[idx];
        }
        for (; idx < len; idx++) {
            answer[idx] = 0;
        }
        return answer;
    }
}