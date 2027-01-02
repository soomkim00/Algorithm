class Solution {
    public int[] solution(int[] arr, int[][] queries) {
        int temp;
        for (int[] q : queries) {
            temp = arr[q[0]];
            arr[q[0]] = arr[q[1]];
            arr[q[1]] = temp;
        }
        return arr;
    }
}