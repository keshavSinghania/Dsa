class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length() == 0){
            return 0;
        }
        int maxLength = 0;

        Set<Character> window = new HashSet<>();
        int left = 0;
        int right = 0;

        while(right < s.length()){
            if(!window.contains(s.charAt(right))){
                window.add(s.charAt(right));
                int currLen = right - left + 1;
                maxLength = Math.max(currLen, maxLength);
                right++;
            }else{
                while(window.contains(s.charAt(right)) || left > right){
                    window.remove(s.charAt(left));
                    left++;
                }
                window.add(s.charAt(right));
                int currLen = right - left + 1;
                maxLength = Math.max(currLen, maxLength);
                right++;
            }
        }
        return maxLength;
    }
}