import java.util.*;

class Solution {
    public int[] solution(int[] arr, boolean[] flag) {
        int max = 0;
        for (int i = 0; i < arr.length; i++) {
            if (flag[i]) max += arr[i] * 2;
        }

        int[] buf = new int[max];
        int size = 0;
        for (int i = 0; i < arr.length; i++) {
            if (flag[i]) {
                for (int j = 0; j < arr[i] * 2; j++) buf[size++] = arr[i];
            } else {
                size -= arr[i];
            }
        }
        return Arrays.copyOf(buf, size);
    }
}