class Solution {
    public String resultingString(String s) {
        if (s == null || s.isEmpty()) {
            return "";
        }

        StringBuilder sb = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int len = sb.length();

            if (len > 0) {
                int diff = Math.abs(sb.charAt(len - 1) - ch);
                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(len - 1);
                    continue;
                }
            }
            sb.append(ch);
        }

        return sb.toString();
    }
}