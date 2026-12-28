class Solution {
    public String longestPalindrome(String s) {
        int len = 0;
        String palin = "";

        for(int i=0; i < s.length(); i++) {

            int left = i, right = i;

            while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
                if(len < (right - left +1)) {
                    palin = s.substring(left, right+1);
                    len = right - left + 1;
                }
                left -= 1;
                right += 1;
            }

            left = i;
            right = i+1;

            while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
                if(len < (right - left +1)) {
                    palin = s.substring(left, right+1);
                    len = right - left + 1;
                }
                left -= 1;
                right += 1;
            }
        }
        return palin;
    }
}
