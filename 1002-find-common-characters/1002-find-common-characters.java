class Solution {
    public int[] count (String s){
        int freq[] = new int[26];
        for (char ch : s.toCharArray()){
            freq[ch - 'a']++;
        }
        return freq;
    }
    public int[] compare (int a[], int b[]){
        int freq[] = new int[26];
        for (int i =0; i<26;i++){
            freq[i] = Math.min(a[i], b[i]);
        }

        return freq;
    }
    public List<String> commonChars(String[] words) {
        int freq[] = count(words[0]);

        for (int i = 1; i<words.length; i++){
            freq = compare(freq, count(words[i]));
        }

        List<String> list = new ArrayList<>();

        for (int i = 0; i<26; i++){
            if (freq[i] != 0){
                char ch = (char)(i + 'a');
                String s = String.valueOf(ch);
                while (freq[i] > 0){
                    list.add(s);
                    freq[i]--;
                }
            }
        }
        return list;
    }
}