class Solution {
    // 최대공약수(GCD): 두 수를 나누어떨어지게 하는 가장 큰 수
    // 유클리드 호제법을 재귀로 구현
    public int GCD(int a, int b){ // LCM을 계산하기 위한 재료
        if(b == 0) return a;
        return GCD(b, a % b); // 나머지가 0이면 현재 a가 최대공약수
        // a를 b로 나눈 나머지를 구하고,
        // (b, 나머지)로 다시 최대공약수를 구함.
        
        
        // 반복문으로 구현하는 방법
        // while (b != 0) {
        // int tmp = b;
        // b = a % b;
        // a = tmp;
        // }
        // return a;
    }
    // 최소공배수(LCM): 두 수의 공통 배수 중 가장 작은 수
    // 모든 신호등의 상태가 처음 상태로 돌아오는 주기를 구할 때 사용
    public int LCM(int a, int b){ // 모든 신호등의 상태가 반복되는 시간 계산
        return (a * b) / GCD(a, b);
        // 두 수의 곱을 최대공약수로 나누면 최소공배수가 됨.
    }
    public int solution(int[][] signals) {
        int answer = -1;  // 모든 신호등이 동시에 노란불이 되는 시간이 없으면 -1 반환.
        int[] cycle = new int[signals.length]; // 각 신호등의 전체 주기를 저장할 배열.
        
        // 각 신호등의 전체 주기를 저장할 배열
        // 전체 주기 = 초록불 시간 + 노란불 시간 + 빨간불 시간
        for(int i = 0; i < signals.length; i++){
            cycle[i] = signals[i][0] + signals[i][1] + signals[i][2];
        }
        
        // 모든 신호등의 상태가 다시 반복되는 전체 주기 계산
        // 첫 번째 신호등의 주기를 기준으로 시작
        int maxCycle = cycle[0];
        // 나머지 신호등의 주기와 차례대로 최소공배수를 구함
        for(int i = 1; i < cycle.length; i++){
            maxCycle = LCM(maxCycle, cycle[i]);
        }
        
        // 1초부터 모든 신호등의 상태가 반복되는 시점까지 확인
        for(int t = 1; t <= maxCycle; t++){
            // 현재 시점에 모든 신호등이 노란불이라고 가정
            boolean allYellow = true;
            
            // 각 신호등이 현재 노란불인지 확인
            for(int i = 0; i < signals.length; i++){
                
                // 현재 시간 t에서 해당 신호등의 주기상 위치 계산
                // (t - 1)을 하는 이유: position을 0이 아닌 1부터 시작하기 위해
                // + 1을 하는 이유: 나머지 결과를 1부터 주기 범위로 바꾸기 위해
                int position = (t - 1) % cycle[i] + 1;    
                
                // 현재 위치가 초록불이 끝난 다음부터
                // 노란불이 끝나는 시점까지라면 노란불
                if(position > signals[i][0] && position <= signals[i][0] + signals[i][1]){
                    continue; // 현재 신호등은 노란불이므로 다음 신호등 확인
                }else{
                    allYellow = false; // 노란불이 아닌 신호등이 하나라도 있으면 false
                    break;
                }
            }
            // 모든 신호등이 노란불이라면 현재 시간 t가 정답
            if(allYellow){
                return t;
            }
        }
        // 모든 주기를 확인했는데도 동시에 노란불이 되는 시간이 없으면 -1 반환
        return answer;
    }
}