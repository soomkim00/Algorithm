class Solution {
    public int solution(int[] num_list) {
        int answer = 0;
        int answer_list[] = new int[31];
        
        for (int i = 2; i <= 30; i++) {
            answer_list[i] = i % 2 == 0 ? answer_list[i / 2] + 1: answer_list[(i - 1) / 2] + 1;
        }

        for (int num : num_list) {
            answer += answer_list[num];
        }
        
        return answer;
    }
}