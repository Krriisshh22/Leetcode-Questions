class Solution {
    static List<List<String>> ans;
    static class Node{
        ArrayList<String> data;
        Node children[] = new Node[26];
        boolean eow = false;

        Node(){
            data = new ArrayList<>();
            for (int i = 0; i<26; i++){
                children[i] = null;
            }
        }
    }

    public static Node root = new Node();

    public static void insert(String s){
        Node curr = root;
        char ch[] = s.toCharArray();
        Arrays.sort(ch);
        for (char c : ch){
            if (curr.children[c-'a'] == null)
                curr.children[c-'a'] = new Node();

            curr = curr.children[c-'a'];
        }

        curr.eow = true;
        curr.data.add(s);
    }
    public static void add (Node root){
        if (root.eow == true){
            ans.add(root.data);
        }

        for (int i = 0; i<26; i++){
            if (root.children[i] != null)
                add(root.children[i]);
        }

    }
    public List<List<String>> groupAnagrams(String[] strs) {
        root = new Node();
        ans = new ArrayList<>();
        for (String str : strs){
            insert(str);
        }
        add(root);
        return ans;
    }
}