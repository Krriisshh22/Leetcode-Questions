class Solution {
    public int minDeletion(String s, int k) {
        int freq[] = new int[26];
        for (char ch : s.toCharArray()){
            freq[ch - 'a']++;
        }

        Arrays.sort(freq);

        int i = 0;
        for (;i<26; i++){
            if (freq[i] > 0)
                break;
        }

        int count = 26-i;
        int ans = 0;
        while (count > k){
            ans += freq[i];
            count--;
            i++;
        }
        return ans;
    }
}