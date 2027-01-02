class Solution {
    public String countAndSay(int n) {
        if(n == 1) return "1";
        StringBuilder sb = new StringBuilder("1");
        for(int j = 1; j < n; j++) {
            StringBuilder temp = new StringBuilder();
            int count = 1;
            char prev = sb.charAt(0);
            for(int i = 1; i < sb.length(); i++) {
                if(prev == sb.charAt(i)) {
                    count++;
                } else {
                    temp.append(count).append(prev);
                    prev = sb.charAt(i);
                    count = 1;
                }
            }
            temp.append(count).append(prev);
            sb = temp;
        }

        return sb.toString();
    }
}