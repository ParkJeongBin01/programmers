class Solution {
    public int GCD(int a, int b){ // 최대공약수
        if(b == 0) return a;
        return GCD(b, a % b);
    }
    public int LCM(int a, int b){ // 최소공약수
        return (a * b) / GCD(a, b); // 최대공약수 이용한 방법.
        
        /* 반복문을 이용한 방법.
        int num = Math.max(a, b);
        while(true){
            if(num % a == 0 && num % b == 0){
                return num;
            }
            num++;
        } */
    }
    public int[] solution(int n, int m) {
        int[] answer = new int[2];
        
        answer[0] = GCD(n, m);
        answer[1] = LCM(n, m);
        
        
        return answer;
    }
}