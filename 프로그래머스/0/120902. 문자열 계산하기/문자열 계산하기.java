class Solution {
    public int solution(String my_string) {
        int answer = 0;
        String[] c = my_string.split(" ");
        
        answer = Integer.parseInt(c[0]);
        
        for(int i = 1; i < c.length; i += 2){
            int num = Integer.parseInt(c[i+1]);
            
            if(c[i].equals("+")){
                answer += num;
            } else {
                answer -= num;
            }
        }
        
    return answer;
    }
}