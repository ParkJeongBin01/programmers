import java.util.*;
class Solution {
    public String solution(String s) {
        // 아스키코드
        // 0~9 : 48~57
        // A~Z : 65~90
        // a~z : 97~122
        
        String[] arr = s.split(""); // arr = ["Z", "b", "c", "d", "e", "f", "g"]
        // 방법 1
//         Arrays.sort(arr); // arr = ["Z", "b", "c", "d", "e", "f", "g"] // 오름차순
//         Collections.reverse(Arrays.asList(arr)); // 내림차순
        
        
        // 방법 2
        Arrays.sort(arr, Collections.reverseOrder());
        
        return String.join("", arr);
    }
}