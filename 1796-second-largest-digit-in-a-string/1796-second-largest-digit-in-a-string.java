class Solution {
    public int secondHighest(String s) {
        int max = -1, secMax = -1;
        for(char c : s.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                continue;
            }
            int digit = c - '0';
            if(digit > max) {
                secMax = max;
                max = digit;
            } else if(digit != max && digit > secMax) {
                secMax = digit;
            } 
        }

        return secMax;
    }
}