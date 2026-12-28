class Solution {
    public int myAtoi(String s) {
        int constant = Integer.MAX_VALUE/10;
        s = s.toLowerCase().trim();
        int n = s.length();
        boolean isNeg = false;
        int ans = 0;
        for (int i = 0; i<n; i++ ){
            char c = s.charAt(i);
            if (i == 0 && c == '-'){
                isNeg = true;
                continue;
            }
            else if (i == 0 && c == '+')
                continue;
            
            else if (!Character.isDigit(c))
                break;

            else {
                int d = c-'0';
                if (ans > Integer.MAX_VALUE / 10 || (ans == Integer.MAX_VALUE / 10 && d > 7)){
                    return (isNeg) ? Integer.MIN_VALUE : Integer.MAX_VALUE;
                }
                ans = ans*10 + d;
            }
        }
        return (isNeg) ? -ans : ans;
    }
}