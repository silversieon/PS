import java.util.*;
class Solution {
    public int[] solution(int[] prices) {
        // Stack에 가격과 해당 가격의 인덱스를 배열로 삽입
        // 새로 넣을 가격이 이전 가격보다 작을 때(떨어졌을 때) 스택에서 값 꺼내기
        // 정답 배열의 특정 가격 인덱스에 (현재 값 인덱스 - 특정 가격 인덱스 = 가격이 떨어지기까지 걸린 시간) 삽입
        // 정답 배열에 값이 0인 값들은 순회하며 총 걸린 시간 삽입, 반복마다 -1씩
        int n = prices.length;
        int[] answer = new int[n];  
        Deque<Integer> stack = new ArrayDeque<>();
        
        for(int i=0; i<n; i++) {
            while(!stack.isEmpty() && (prices[i] < prices[stack.peek()])) {
                int idx = stack.pop();
                answer[idx] = i-idx;
            }
            stack.push(i);
        }
        while(!stack.isEmpty()) {
            int idx = stack.pop();
            answer[idx] = n-1 - idx;
        }
        return answer;
    }
}

// 33분