class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n1 = s1.length();
        int n2 = s2.length();

        if (n1 > n2)
            return false;

        int count1[] = new int[26];
        int count2[] = new int[26];

        for (int i= 0; i<n1; i++){
            count1[s1.charAt(i)-'a']++;
            count2[s2.charAt(i)-'a']++;
        }

        if (Arrays.equals(count1, count2))
            return true;

        for (int j = n1; j<n2; j++){
            count2[s2.charAt(j)-'a']++;
            count2[s2.charAt(j-n1)-'a']--;
            if (Arrays.equals(count1, count2))
                return true;
        }
        return false;
    }
}