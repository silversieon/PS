import java.util.*;
class Solution {
    public int[] solution(int[] prices) {
        // Stack에 가격 하나씩 삽입
        // 새로 넣을 가격이 이전 가격보다 작을 때(떨어졌을 때) 스택에서 값 꺼내기
        // stack.size() 인덱스에 1초씩 증가시키며 현재 넣을 값 보다 큰 값들을 반복해서 꺼냄
        // 정답 배열에 값이 0인 값들은 순회하며 총 걸린 시간 삽입, 반복마다 -1씩
        int n = prices.length;
        int totalCount = n-1;
        int[] answer = new int[n];
        
        Deque<int[]> stack = new ArrayDeque<>();
        stack.push(new int[]{prices[0], 0});
        
        for(int i=1; i<n; i++) {
            int count = i;
            while(!stack.isEmpty() && (prices[i] < stack.peek()[0])) {
                int[] price = stack.pop();
                answer[price[1]] = i-price[1];
                count++;
            }
            stack.push(new int[]{prices[i], i});
        }
        for(int i=0; i<n; i++) {
            if(answer[i] == 0) answer[i] = totalCount;
            totalCount--;
        }
        return answer;
    }
}

// 33분