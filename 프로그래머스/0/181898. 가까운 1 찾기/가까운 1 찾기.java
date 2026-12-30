class Solution {
    public int solution(int[] arr, int idx) {
        int answer = -1; // 초기값 -1로 설정.
        
        if(arr[idx] == 1) return idx; // idx에 1이 있으면 우선 출력.
        
        for(int i = idx ; i < arr.length - 1; i++){ // i를 idx로 설정; 아래 i를 +1로 계산했기에 arr길이를 -1로 설정.
            if(arr[i + 1] == 0) continue; // 5번째 줄을 했기에 중복으로 계산하지 않기 위해 i(idx) + 1 하였음.
            else {
                answer = i + 1; // idx보다 크면서 원소가 1인 인덱스를 answer에 대입.
                break;
            } 
                
            
        }
        
        return answer;
    }
}