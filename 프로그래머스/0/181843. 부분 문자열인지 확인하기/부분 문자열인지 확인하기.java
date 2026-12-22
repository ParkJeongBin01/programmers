class Solution {
    public int solution(String my_string, String target) {
        int answer = 0;
        int n = 0;
        int t = target.length();
        
        while(n < my_string.length() - target.length() + 1){
            if(my_string.substring(n++, t++).equals(target)){
                answer++;
                return answer;
            }
        }
        return answer;
    }
}