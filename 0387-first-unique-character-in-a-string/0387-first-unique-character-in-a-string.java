class Solution {
    public int firstUniqChar(String s) {
        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();
        for (int i =0; i<s.length(); i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }

        for (Character c : map.keySet()){
            if (map.get(c) == 1)
                return s.indexOf(c);
        }
        return -1;
    }
}