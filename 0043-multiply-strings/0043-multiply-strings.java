class Solution {
    public String multiply(String num1, String num2) {
        int n = num1.length();
        int m = num2.length();

        int[] result = new int[n + m];
        for(int i = n - 1; i >= 0; i--) {
            int d1 = num1.charAt(i) - '0';
            for(int j = m - 1; j >= 0; j--) {
                int d2 = num2.charAt(j) - '0';
                int ones = i + j + 1;
                int tens = i + j;

                int num = d1 * d2 + result[ones];
                result[ones] = num % 10;
                result[tens] += num / 10;
            }
        }

        int i = 0;
        for(; i < n + m; i++) {
            if(result[i] != 0) break;
        }
        StringBuilder sb = new StringBuilder();
        for(; i < n + m; i++) {
            sb.append(result[i]);
        }

        return sb.isEmpty() ? "0" : sb.toString();
    }
}