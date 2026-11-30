class Solution {
    static class Node{
        Node children[] = new Node[26];
        boolean eow = false;

        Node(){
            for (int i=0; i<26; i++){
                children[i] = null;
            }
        }
    }
    public static String ans = "";
    public static Node root = new Node();

    public static void insert(String str){
        Node curr = root;
        for (int i =0; i<str.length(); i++){
            char ch = str.charAt(i);
            int idx = ch-'a';
            if (curr.children[idx] == null)
                curr.children[idx] = new Node();

            curr = curr.children[idx];
        }
        curr.eow = true;
    }

    public static void longest(Node root, StringBuilder temp){
        if (root == null)
            return;

        for (int i =0; i<26; i++){
            if (root.children[i] != null && root.children[i].eow == true){
                temp.append((char)(i+'a'));
                if (temp.length() > ans.length())
                    ans = temp.toString();

                longest(root.children[i], temp);
                temp.deleteCharAt(temp.length()-1);
            }
        }
    }

    public String longestWord(String[] words) {
        root = new Node();
        ans = new String("");
        for (String s : words){
            insert(s);
        }
        longest(root, new StringBuilder(""));
        return ans; 
        
    }
}