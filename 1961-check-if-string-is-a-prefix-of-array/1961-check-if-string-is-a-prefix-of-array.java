class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        int n = words.length;
        while (s != "" && i < n){
            String t = words[i];
            if (s.startsWith(t)){
                i++;
                s = s.substring(t.length());
            }
            else
                return false;
        }
        return (s.equals(""));
    }
}